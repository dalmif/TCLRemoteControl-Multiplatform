package com.tclremote.data

class CommandProvider {
    // Volume
    fun volumeUp(): String = "149>>21"
    fun volumeDown(): String = "149>>22"
    fun mute(): String = "149>>23"

    // D-Pad navigation
    fun dpadUp(): String = "149>>11"
    fun dpadDown(): String = "149>>12"
    fun dpadLeft(): String = "149>>13"
    fun dpadRight(): String = "149>>14"
    fun dpadOk(): String = "149>>15"

    // Control buttons
    fun power(): String = "149>>20"
    fun home(): String = "149>>19"
    fun back(): String = "149>>16"
    fun input(): String = "149>>29"
    fun settings(): String = "149>>18"

    // Channel
    fun channelUp(): String = "149>>27"
    fun channelDown(): String = "149>>28"

    // Media playback
    fun play(): String = "149>>85"
    fun previous(): String = "149>>88"
    fun next(): String = "149>>87"
}
