package com.autodiag.android.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bluetooth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.autodiag.android.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ConnectionOverlay(
    onConnected: () -> Unit,
    onDismiss: () -> Unit
) {
    var status by remember { mutableStateOf("idle") }
    val scope = rememberCoroutineScope()

    fun startHandshake() {
        status = "connecting"
        scope.launch {
            delay(3000)
            if (Math.random() > 0.05) {
                status = "connected"
                delay(1500)
                onConnected()
            } else {
                status = "error"
            }
        }
    }

    Dialog(onDismissRequest = {}) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Card,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Border, RoundedCornerShape(24.dp))
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .height(100.dp)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    when (status) {
                        "idle" -> Icon(Icons.Default.Bluetooth, null, tint = Primary, modifier = Modifier.size(64.dp))
                        "connecting" -> CircularProgressIndicator(color = Primary)
                        "connected" -> Icon(Icons.Default.CheckCircle, null, tint = Success, modifier = Modifier.size(64.dp))
                        "error" -> Icon(Icons.Default.Error, null, tint = Danger, modifier = Modifier.size(64.dp))
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = when (status) {
                        "idle" -> "OBD-II Interface"
                        "connecting" -> "Establishing Handshake..."
                        "connected" -> "ECU Linked!"
                        "error" -> "Connection Failed"
                        else -> ""
                    },
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = Text,
                        textAlign = TextAlign.Center
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = when (status) {
                        "idle" -> "Please connect to your vehicle's OBD-II adapter to begin diagnostics."
                        "connecting" -> "Analyzing protocol (ISO 15765-4 CAN)..."
                        "connected" -> "Communication bridge established successfully."
                        "error" -> "Unable to find adapter. Please check power and try again."
                        else -> ""
                    },
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = TextMuted,
                        textAlign = TextAlign.Center,
                        lineHeight = 20.sp
                    )
                )

                Spacer(modifier = Modifier.height(32.dp))

                if (status == "idle") {
                    Button(
                        onClick = { startHandshake() },
                        colors = ButtonDefaults.buttonColors(containerColor = Primary),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().height(50.dp)
                    ) {
                        Icon(Icons.Default.DirectionsCar, null, tint = Color.Black, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("CONNECT NOW", color = Color.Black, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    }
                } else if (status == "error") {
                    Button(
                        onClick = { status = "idle" },
                        colors = ButtonDefaults.buttonColors(containerColor = Danger),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().height(50.dp)
                    ) {
                        Text("RETRY CONNECTION", color = Color.White, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    }
                }
            }
        }
    }
}
