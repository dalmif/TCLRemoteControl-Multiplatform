package com.tclremote.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import tclremote.composeapp.generated.resources.Res
import tclremote.composeapp.generated.resources.router

// Same color palette as RemoteScreen
private val BackgroundColor = Color(0xFF0B1120)
private val SurfaceLighterColor = Color(0xFF1E293B)
private val AccentBlue = Color(0xFF3B82F6)
private val TextPrimary = Color(0xFFE2E8F0)
private val TextSecondary = Color(0xFF94A3B8)
private val InfoBlueBg = Color(0xFF0F1D3D)
private val InfoBlueBorder = Color(0xFF1E3A5F)

@Composable
fun ConnectScreen(
    initialIp: String,
    onConnect: (String) -> Unit
) {
    var ip by remember { mutableStateOf(initialIp) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(horizontal = 28.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // --- Header ---
        Spacer(Modifier.height(16.dp))
        Text(
            text = "Connect to TV",
            color = TextPrimary,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
        )

        Spacer(Modifier.height(32.dp))

        // --- Router / Wi-Fi illustration ---
        Box(
            modifier = Modifier
                .size(140.dp)
                .clip(CircleShape)
                .background(SurfaceLighterColor),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(Res.drawable.router),
                contentDescription = "Router",
                modifier = Modifier.size(56.dp),
                tint = AccentBlue,
            )
        }

        Spacer(Modifier.height(28.dp))

        // --- Title ---
        Text(
            text = "Enter TV IP Address",
            color = TextPrimary,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
        )

        Spacer(Modifier.height(12.dp))

        // --- Subtitle ---
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = TextSecondary)) {
                    append("You can find your TV\u2019s IP address in ")
                }
                withStyle(SpanStyle(color = TextPrimary, fontWeight = FontWeight.SemiBold)) {
                    append("Settings > Network > Network Status")
                }
                withStyle(SpanStyle(color = TextSecondary)) {
                    append(" on your smart TV.")
                }
            },
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            lineHeight = 20.sp,
        )

        Spacer(Modifier.height(28.dp))

        // --- IP Address label ---
        Text(
            text = "IP Address",
            color = TextPrimary,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(Modifier.height(8.dp))

        // --- IP input field ---
        BasicTextField(
            value = ip,
            onValueChange = { newValue -> ip = newValue.filter { it.isDigit() || it == '.' } },
            singleLine = true,
            textStyle = TextStyle(
                color = TextPrimary,
                fontSize = 16.sp,
                fontFamily = FontFamily.Monospace,
            ),
            cursorBrush = SolidColor(AccentBlue),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    val value = ip.trim()
                    if (value.isNotEmpty()) onConnect(value)
                }
            ),
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SurfaceLighterColor)
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    if (ip.isEmpty()) {
                        Text(
                            text = "192.168.1.XX",
                            color = TextSecondary.copy(alpha = 0.5f),
                            fontSize = 16.sp,
                            fontFamily = FontFamily.Monospace,
                        )
                    }
                    innerTextField()
                }
            },
        )

        Spacer(Modifier.height(16.dp))

        // --- Info banner ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(InfoBlueBg)
                .border(1.dp, InfoBlueBorder, RoundedCornerShape(12.dp))
                .padding(14.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(AccentBlue),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "i",
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
            Spacer(Modifier.width(10.dp))
            Text(
                text = "Make sure your phone and TV are connected to the same Wi-Fi network for a stable connection.",
                color = TextSecondary,
                fontSize = 13.sp,
                lineHeight = 18.sp,
            )
        }

        Spacer(Modifier.weight(1f))

        // --- Connect Now button ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(AccentBlue)
                .clickable {
                    val value = ip.trim()
                    if (value.isNotEmpty()) onConnect(value)
                },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "Connect Now",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(Modifier.height(32.dp))
    }
}
