package com.tclremote.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp

@Composable
fun ConnectScreen(
    initialIp: String,
    onConnect: (String) -> Unit
) {
    var ip by remember { mutableStateOf(TextFieldValue(initialIp)) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Enter TV IP")
        OutlinedTextField(
            value = ip,
            onValueChange = { ip = it },
            singleLine = true,
            label = { Text("IP Address") }
        )
        Button(
            onClick = {
                val value = ip.text.trim()
                if (value.isNotEmpty()) {
                    onConnect(value)
                }
            }
        ) {
            Text("Connect")
        }
    }
}
