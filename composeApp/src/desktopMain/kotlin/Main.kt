import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import com.tclremote.App
import com.tclremote.di.appModule
import com.tclremote.platform.ConnectionRepository
import com.tclremote.platform.ConnectionRepositoryDesktop
import org.koin.core.context.startKoin
import org.koin.dsl.module
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.res.loadImageBitmap
import java.io.File
import java.io.PrintWriter
import java.io.StringWriter

fun main() {
    installCrashLogger()
    application {
        startKoin {
            modules(
                appModule,
                module {
                    single<ConnectionRepository> { ConnectionRepositoryDesktop() }
                }
            )
        }

        val windowState = WindowState(size = DpSize(380.dp, 720.dp))
        @Suppress("DEPRECATION")
        val appIcon = BitmapPainter(
            loadImageBitmap(this::class.java.classLoader!!.getResourceAsStream("icon.png")!!)
        )

        Window(
            onCloseRequest = ::exitApplication,
            title = "TCL Remote",
            icon = appIcon,
            resizable = false,
            undecorated = true,
            state = windowState,
        ) {
            Box(
                Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()
                            val current = windowState.position
                            if (current is WindowPosition.Absolute) {
                                windowState.position = WindowPosition.Absolute(
                                    x = current.x + dragAmount.x.toDp(),
                                    y = current.y + dragAmount.y.toDp(),
                                )
                            }
                        }
                    }
            ) {
                App()

                // macOS-style traffic light buttons
                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(start = 12.dp, top = 12.dp),
                ) {
                    // Close (red)
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFF5F57))
                            .clickable { exitApplication() },
                    )
                    Spacer(Modifier.width(8.dp))
                    // Minimize (yellow)
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFEBC2E))
                            .clickable { windowState.isMinimized = true },
                    )
                }
            }
        }
    }
}

/** Log uncaught exceptions to a file so we can debug when the .app exits immediately. */
private fun installCrashLogger() {
    Thread.setDefaultUncaughtExceptionHandler { _, e ->
        val logDir = File(System.getProperty("user.home"), "Library/Logs/TCL Remote")
        logDir.mkdirs()
        val logFile = File(logDir, "crash.log")
        logFile.appendText(
            "\n--- ${java.time.Instant.now()} ---\n" +
                stackTraceToString(e) +
                "\n"
        )
        System.err.println("TCL Remote crashed. Log written to: ${logFile.absolutePath}")
        e.printStackTrace()
    }
}

private fun stackTraceToString(e: Throwable): String {
    StringWriter().use { sw ->
        PrintWriter(sw).use { pw ->
            e.printStackTrace(pw)
            return sw.toString()
        }
    }
}
