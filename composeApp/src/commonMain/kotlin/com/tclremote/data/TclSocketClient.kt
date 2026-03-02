package com.tclremote.data

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.DataInputStream
import java.io.DataOutputStream
import java.net.Inet4Address
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.Socket
import java.util.UUID

class TclSocketClient(
    private val heartbeatIntervalMs: Long = 20_000L
) {
    interface Listener {
        fun onConnected()
        fun onDisconnected(reason: String)
    }

    private var socket: Socket? = null
    private var output: DataOutputStream? = null
    private var input: DataInputStream? = null

    private var heartbeatJob: Job? = null
    private var readerJob: Job? = null
    private var listener: Listener? = null
    @Volatile private var closedByUser: Boolean = false

    suspend fun connect(
        ip: String,
        phoneName: String,
        uuid: String,
        port: Int = 6553,
        timeoutMs: Int = 10_000
    ): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            closedByUser = false
            val address = resolveIPv4(ip) ?: InetAddress.getByName(ip)
            val s = Socket()
            s.connect(InetSocketAddress(address, port), timeoutMs)
            s.tcpNoDelay = true
            s.keepAlive = true
            socket = s
            output = DataOutputStream(s.getOutputStream())
            input = DataInputStream(s.getInputStream())

            sendFrame(buildHandshake(phoneName, uuid))
            readFrame()

            startHeartbeat()
            startReader()
            listener?.onConnected()
            Result.success(Unit)
        } catch (e: Exception) {
            closeQuietly()
            listener?.onDisconnected(e.message ?: "connect failed")
            Result.failure(e)
        }
    }

    suspend fun send(message: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            sendFrame(message)
            Result.success(Unit)
        } catch (e: Exception) {
            listener?.onDisconnected(e.message ?: "send failed")
            Result.failure(e)
        }
    }

    suspend fun disconnect() {
        withContext(Dispatchers.IO) {
            closedByUser = true
            stopJobs()
            closeQuietly()
        }
    }

    private fun startHeartbeat() {
        val scope = CoroutineScope(Dispatchers.IO)
        heartbeatJob = scope.launch {
            while (isActive) {
                try {
                    sendFrame("150>>")
                } catch (e: Exception) {
                    if (!closedByUser) {
                        listener?.onDisconnected(e.message ?: "heartbeat failed")
                    }
                    break
                }
                kotlinx.coroutines.delay(heartbeatIntervalMs)
            }
        }
    }

    private fun startReader() {
        val scope = CoroutineScope(Dispatchers.IO)
        readerJob = scope.launch {
            while (isActive) {
                try {
                    readFrame()
                } catch (e: Exception) {
                    if (!closedByUser) {
                        listener?.onDisconnected(e.message ?: "socket closed")
                    }
                    break
                }
            }
        }
    }

    private suspend fun stopJobs() {
        heartbeatJob?.cancel()
        readerJob?.cancel()
        heartbeatJob?.cancelAndJoin()
        readerJob?.cancelAndJoin()
        heartbeatJob = null
        readerJob = null
    }

    private fun resolveIPv4(host: String): Inet4Address? {
        return try {
            InetAddress.getAllByName(host)
                .filterIsInstance<Inet4Address>()
                .firstOrNull()
        } catch (_: Exception) {
            null
        }
    }

    private fun buildHandshake(phoneName: String, uuid: String): String {
        val safeUuid = if (uuid.isBlank()) UUID.randomUUID().toString() else uuid
        return "159>>$phoneName>>1>>$safeUuid"
    }

    private fun sendFrame(message: String) {
        val out = output ?: throw IllegalStateException("not connected")
        val bytes = message.toByteArray(Charsets.UTF_8)
        out.writeInt(bytes.size)
        out.flush()
        out.write(bytes)
        out.flush()
    }

    private fun readFrame(): String {
        val inp = input ?: throw IllegalStateException("not connected")
        val length = inp.readInt()
        if (length < 0) {
            throw IllegalStateException("invalid frame length: $length")
        }
        val buffer = ByteArray(length)
        inp.readFully(buffer)
        return String(buffer, Charsets.UTF_8)
    }

    private fun closeQuietly() {
        try { input?.close() } catch (_: Exception) {}
        try { output?.close() } catch (_: Exception) {}
        try { socket?.close() } catch (_: Exception) {}
        input = null
        output = null
        socket = null
    }

    fun setListener(listener: Listener?) {
        this.listener = listener
    }
}
