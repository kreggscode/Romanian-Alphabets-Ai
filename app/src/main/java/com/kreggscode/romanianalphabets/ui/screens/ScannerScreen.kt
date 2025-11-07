package com.kreggscode.romanianalphabets.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kreggscode.romanianalphabets.ui.components.AnimatedGradientButton
import com.kreggscode.romanianalphabets.ui.components.GlassmorphicCard
import com.kreggscode.romanianalphabets.ui.components.PulsingIcon
import com.kreggscode.romanianalphabets.ui.theme.Indigo

@Composable
fun ScannerScreen() {
    var isScanning by remember { mutableStateOf(false) }
    var scannedText by remember { mutableStateOf("") }
    var translatedText by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .padding(top = 40.dp, bottom = 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header
            Text(
                text = "AI Scanner",
                style = MaterialTheme.typography.displaySmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Scan objects and get Romanian translations",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Camera Preview Placeholder
            GlassmorphicCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        if (isScanning) {
                            PulsingIcon(
                                icon = Icons.Default.CameraAlt,
                                modifier = Modifier.size(80.dp),
                                tint = Color.White
                            )
                            Text(
                                text = "Scanning...",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.CameraAlt,
                                contentDescription = "Camera",
                                tint = Color.White,
                                modifier = Modifier.size(80.dp)
                            )
                            Text(
                                text = "Camera Preview",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White
                            )
                            Text(
                                text = "Point camera at objects to scan",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.7f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // Results
            if (scannedText.isNotEmpty()) {
                GlassmorphicCard(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Detected:",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            text = scannedText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White
                        )

                        if (translatedText.isNotEmpty()) {
                            Divider(
                                color = Color.White.copy(alpha = 0.3f),
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                            Text(
                                text = "Romanian:",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                            Text(
                                text = translatedText,
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = Color.White
                            )
                        }
                    }
                }
            }

            // Scan Button
            AnimatedGradientButton(
                text = if (isScanning) "Stop Scanning" else "Start Scanning",
                onClick = {
                    isScanning = !isScanning
                    if (isScanning) {
                        // Simulate scanning
                        scannedText = "Book"
                        translatedText = "Carte"
                    } else {
                        scannedText = ""
                        translatedText = ""
                    }
                },
                icon = Icons.Default.CameraAlt,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = "Uses Google ML Kit for object detection",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                textAlign = TextAlign.Center
            )
        }
    }
}
