package com.tclremote.data

class CommandProvider {
    // Volume
    fun volumeUp(): String = "149>>21"   // TR_KEY_VOL_UP
    fun volumeDown(): String = "149>>22" // TR_KEY_VOL_DOWN
    fun mute(): String = "149>>23"       // TR_KEY_MUTE

    // D-Pad navigation
    fun dpadUp(): String = "149>>11"     // TR_KEY_UP
    fun dpadDown(): String = "149>>12"   // TR_KEY_DOWN
    fun dpadLeft(): String = "149>>13"   // TR_KEY_LEFT
    fun dpadRight(): String = "149>>14"  // TR_KEY_RIGHT
    fun dpadOk(): String = "149>>15"     // TR_KEY_OK

    // Control buttons
    fun power(): String = "149>>20"      // TR_KEY_POWER
    fun home(): String = "149>>19"       // TR_KEY_MAINMENU
    fun back(): String = "149>>16"       // TR_KEY_BACK
    fun input(): String = "149>>29"      // TR_KEY_SOURCE
    fun settings(): String = "149>>18"   // TR_KEY_SUBMENU
    fun cast(): String = "TODO"          // TODO: no TR_KEY mapping found in IpMessageConst

    // Channel
    fun channelUp(): String = "149>>27"  // TR_KEY_CH_UP
    fun channelDown(): String = "149>>28" // TR_KEY_CH_DOWN

    // Media playback
    fun play(): String = "149>>26"       // TR_KEY_PLAYBACK
    fun previous(): String = "TODO"      // TODO: MEDIA_PLAY_PREVIOUS=176 is a separate command type, not a key code
    fun next(): String = "TODO"          // TODO: MEDIA_PLAY_NEXT=177 is a separate command type, not a key code
}
