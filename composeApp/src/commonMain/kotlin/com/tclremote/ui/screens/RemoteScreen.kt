package com.tclremote.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import tclremote.composeapp.generated.resources.Res
import tclremote.composeapp.generated.resources.arrow_bottom
import tclremote.composeapp.generated.resources.arrow_left
import tclremote.composeapp.generated.resources.arrow_right
import tclremote.composeapp.generated.resources.arrow_up
import tclremote.composeapp.generated.resources.back_button
import tclremote.composeapp.generated.resources.cast
import tclremote.composeapp.generated.resources.down
import tclremote.composeapp.generated.resources.home_button
import tclremote.composeapp.generated.resources.input
import tclremote.composeapp.generated.resources.minus
import tclremote.composeapp.generated.resources.mute
import tclremote.composeapp.generated.resources.next
import tclremote.composeapp.generated.resources.play
import tclremote.composeapp.generated.resources.plus
import tclremote.composeapp.generated.resources.power
import tclremote.composeapp.generated.resources.previous
import tclremote.composeapp.generated.resources.settings
import tclremote.composeapp.generated.resources.up

// Color palette
private val BackgroundColor = Color(0xFF0B1120)
private val SurfaceColor = Color(0xFF151D2E)
private val SurfaceLighterColor = Color(0xFF1E293B)
private val AccentBlue = Color(0xFF3B82F6)
private val GreenOnline = Color(0xFF22C55E)
private val TextPrimary = Color(0xFFE2E8F0)
private val TextSecondary = Color(0xFF94A3B8)
private val DpadRingColor = Color(0xFF1E293B)

@Composable
fun RemoteScreen(
    ip: String,
    isConnected: Boolean,
    statusText: String,
    onIpClick: () -> Unit,
    onPower: () -> Unit,
    onInput: () -> Unit,
    onSettings: () -> Unit,
    onDpadUp: () -> Unit,
    onDpadDown: () -> Unit,
    onDpadLeft: () -> Unit,
    onDpadRight: () -> Unit,
    onDpadOk: () -> Unit,
    onBack: () -> Unit,
    onHome: () -> Unit,
    onMute: () -> Unit,
    onVolumeUp: () -> Unit,
    onVolumeDown: () -> Unit,
    onChannelUp: () -> Unit,
    onChannelDown: () -> Unit,
    onPrevious: () -> Unit,
    onPlay: () -> Unit,
    onNext: () -> Unit,
) {
    val haptic = LocalHapticFeedback.current
    fun withHaptic(action: () -> Unit): () -> Unit = {
        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        action()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(start = 24.dp, end = 24.dp, top = 32.dp, bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // --- Status bar ---
        StatusBar(
            ip = ip,
            isConnected = isConnected,
            onIpClick = onIpClick,
            onPower = withHaptic(onPower),
        )

        Spacer(Modifier.height(12.dp))

        // --- Input selector row ---
        InputSelectorRow(
            onInput = withHaptic(onInput),
            onSettings = withHaptic(onSettings),
        )

        Spacer(Modifier.height(28.dp))

        // --- D-Pad ---
        DPad(
            onUp = withHaptic(onDpadUp),
            onDown = withHaptic(onDpadDown),
            onLeft = withHaptic(onDpadLeft),
            onRight = withHaptic(onDpadRight),
            onOk = withHaptic(onDpadOk),
        )

        Spacer(Modifier.height(24.dp))

        // --- Volume, Middle controls, Channel ---
        ControlsRow(
            onVolumeUp = withHaptic(onVolumeUp),
            onVolumeDown = withHaptic(onVolumeDown),
            onBack = withHaptic(onBack),
            onHome = withHaptic(onHome),
            onMute = withHaptic(onMute),
            onChannelUp = withHaptic(onChannelUp),
            onChannelDown = withHaptic(onChannelDown),
        )

        Spacer(Modifier.height(24.dp))

        // --- Media controls ---
        MediaControls(
            onPrevious = withHaptic(onPrevious),
            onPlay = withHaptic(onPlay),
            onNext = withHaptic(onNext),
        )
    }
}

// ── Status Bar ──────────────────────────────────────────────────────────────────

@Composable
private fun StatusBar(
    ip: String,
    isConnected: Boolean,
    onIpClick: () -> Unit,
    onPower: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(SurfaceColor)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .clickable(onClick = onIpClick),
        ) {
            Text(
                text = if (isConnected) "CONNECTED" else "DISCONNECTED",
                color = if (isConnected) GreenOnline else Color(0xFFEF4444),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
            )
            Spacer(Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = ip.ifBlank { "TV" },
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                if (isConnected) {
                    Spacer(Modifier.width(6.dp))
                    Canvas(modifier = Modifier.size(8.dp)) {
                        drawCircle(color = GreenOnline)
                    }
                }
            }
        }

        Spacer(Modifier.width(4.dp))
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(SurfaceLighterColor)
                .clickable(onClick = onPower),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(Res.drawable.power),
                contentDescription = "Power",
                modifier = Modifier.size(16.dp),
                tint = Color(0xFFEF4444),
            )
        }
    }
}

// ── Input Selector ──────────────────────────────────────────────────────────────

@Composable
private fun InputSelectorRow(
    onInput: () -> Unit,
    onSettings: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(SurfaceLighterColor)
                .clickable(onClick = onInput)
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(Res.drawable.input),
                contentDescription = "Input",
                modifier = Modifier.size(14.dp),
                tint = TextPrimary,
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Change Input",
                color = TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
            )
        }
        Spacer(Modifier.width(12.dp))
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(SurfaceLighterColor)
                .clickable(onClick = onSettings),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(Res.drawable.settings),
                contentDescription = "Settings",
                modifier = Modifier.size(16.dp),
                tint = TextSecondary,
            )
        }
    }
}

// ── D-Pad ───────────────────────────────────────────────────────────────────────

@Composable
private fun DPad(
    onUp: () -> Unit,
    onDown: () -> Unit,
    onLeft: () -> Unit,
    onRight: () -> Unit,
    onOk: () -> Unit,
) {
    val dpadSize = 220.dp

    Box(
        modifier = Modifier.size(dpadSize),
        contentAlignment = Alignment.Center,
    ) {
        // Outer ring
        Canvas(modifier = Modifier.matchParentSize()) {
            drawCircle(
                color = DpadRingColor,
                radius = size.minDimension / 2,
                style = Stroke(width = 2.dp.toPx()),
            )
        }

        // Up arrow
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp)
                .size(48.dp)
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() },
                    onClick = onUp,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(Res.drawable.arrow_up),
                contentDescription = "Up",
                modifier = Modifier.size(20.dp),
                tint = TextSecondary,
            )
        }

        // Down arrow
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp)
                .size(48.dp)
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() },
                    onClick = onDown,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(Res.drawable.arrow_bottom),
                contentDescription = "Down",
                modifier = Modifier.size(20.dp),
                tint = TextSecondary,
            )
        }

        // Left arrow
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 16.dp)
                .size(48.dp)
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() },
                    onClick = onLeft,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(Res.drawable.arrow_left),
                contentDescription = "Left",
                modifier = Modifier.size(14.dp),
                tint = TextSecondary,
            )
        }

        // Right arrow
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 16.dp)
                .size(48.dp)
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() },
                    onClick = onRight,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(Res.drawable.arrow_right),
                contentDescription = "Right",
                modifier = Modifier.size(14.dp),
                tint = TextSecondary,
            )
        }

        // OK button (center)
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            AccentBlue,
                            AccentBlue.copy(alpha = 0.8f),
                        )
                    )
                )
                .clickable(onClick = onOk),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "OK",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

// ── Volume, Middle Controls, Channel ────────────────────────────────────────────

@Composable
private fun ControlsRow(
    onVolumeUp: () -> Unit,
    onVolumeDown: () -> Unit,
    onBack: () -> Unit,
    onHome: () -> Unit,
    onMute: () -> Unit,
    onChannelUp: () -> Unit,
    onChannelDown: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Volume (left)
        VerticalControlGroup(
            label = "VOL",
            onTopClick = onVolumeUp,
            topContent = {
                Icon(
                    painter = painterResource(Res.drawable.plus),
                    contentDescription = "Volume Up",
                    modifier = Modifier.size(14.dp),
                    tint = TextSecondary,
                )
            },
            onBottomClick = onVolumeDown,
            bottomContent = {
                Icon(
                    painter = painterResource(Res.drawable.minus),
                    contentDescription = "Volume Down",
                    modifier = Modifier.size(14.dp),
                    tint = TextSecondary,
                )
            },
        )

        // Back / Home / Mute (center column)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            RoundButton(onClick = onBack) {
                Icon(
                    painter = painterResource(Res.drawable.back_button),
                    contentDescription = "Back",
                    modifier = Modifier.size(20.dp),
                    tint = TextSecondary,
                )
            }
            RoundButton(onClick = onHome) {
                Icon(
                    painter = painterResource(Res.drawable.home_button),
                    contentDescription = "Home",
                    modifier = Modifier.size(20.dp),
                    tint = TextSecondary,
                )
            }
            RoundButton(onClick = onMute) {
                Icon(
                    painter = painterResource(Res.drawable.mute),
                    contentDescription = "Mute",
                    modifier = Modifier.size(20.dp),
                    tint = TextSecondary,
                )
            }
        }

        // Channel (right)
        VerticalControlGroup(
            label = "CH",
            onTopClick = onChannelUp,
            topContent = {
                Icon(
                    painter = painterResource(Res.drawable.up),
                    contentDescription = "Channel Up",
                    modifier = Modifier.size(14.dp),
                    tint = TextSecondary,
                )
            },
            onBottomClick = onChannelDown,
            bottomContent = {
                Icon(
                    painter = painterResource(Res.drawable.down),
                    contentDescription = "Channel Down",
                    modifier = Modifier.size(14.dp),
                    tint = TextSecondary,
                )
            },
        )
    }
}

@Composable
private fun VerticalControlGroup(
    label: String,
    onTopClick: () -> Unit,
    topContent: @Composable () -> Unit,
    onBottomClick: () -> Unit,
    bottomContent: @Composable () -> Unit,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp, bottomStart = 4.dp, bottomEnd = 4.dp))
                .background(SurfaceLighterColor)
                .clickable(onClick = onTopClick),
            contentAlignment = Alignment.Center,
        ) {
            topContent()
        }

        Text(
            text = label,
            color = TextSecondary,
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 1.sp,
        )

        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp, bottomStart = 14.dp, bottomEnd = 14.dp))
                .background(SurfaceLighterColor)
                .clickable(onClick = onBottomClick),
            contentAlignment = Alignment.Center,
        ) {
            bottomContent()
        }
    }
}

// ── Media Controls ──────────────────────────────────────────────────────────────

@Composable
private fun MediaControls(
    onPrevious: () -> Unit,
    onPlay: () -> Unit,
    onNext: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onPrevious, modifier = Modifier.size(48.dp)) {
            Icon(
                painter = painterResource(Res.drawable.previous),
                contentDescription = "Previous",
                modifier = Modifier.size(22.dp),
                tint = TextSecondary,
            )
        }

        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(Color.White)
                .clickable(onClick = onPlay),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(Res.drawable.play),
                contentDescription = "Play",
                modifier = Modifier.size(20.dp),
                tint = Color.Black,
            )
        }

        IconButton(onClick = onNext, modifier = Modifier.size(48.dp)) {
            Icon(
                painter = painterResource(Res.drawable.next),
                contentDescription = "Next",
                modifier = Modifier.size(22.dp),
                tint = TextSecondary,
            )
        }
    }
}

// ── Shared Components ───────────────────────────────────────────────────────────

@Composable
private fun RoundButton(
    onClick: () -> Unit,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(SurfaceLighterColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}
