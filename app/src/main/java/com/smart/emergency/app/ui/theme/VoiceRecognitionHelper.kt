package com.smart.emergency.app.ui.theme

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

@Composable
fun VoiceMicButton(
    onResult: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var isListening by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }
    var statusText by remember { mutableStateOf("Tap to speak") }
    var speechRecognizer by remember { mutableStateOf<SpeechRecognizer?>(null) }

    // Pulse animation when listening
    val infiniteTransition = rememberInfiniteTransition(label = "mic")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    fun startListening() {
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            statusText = "Speech recognition not available on this device"
            return
        }

        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context)
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-ZA")
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Describe the emergency...")
        }

        speechRecognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                isListening = true
                statusText = "Listening... speak now"
            }
            override fun onBeginningOfSpeech() {
                statusText = "Hearing you..."
            }
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {
                statusText = "Processing..."
                isListening = false
            }
            override fun onError(error: Int) {
                isListening = false
                statusText = when (error) {
                    SpeechRecognizer.ERROR_NO_MATCH -> "Could not understand. Try again."
                    SpeechRecognizer.ERROR_NETWORK -> "Network error. Try again."
                    SpeechRecognizer.ERROR_AUDIO -> "Audio error. Try again."
                    else -> "Error occurred. Try again."
                }
            }
            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(
                    SpeechRecognizer.RESULTS_RECOGNITION
                )
                if (!matches.isNullOrEmpty()) {
                    val spokenText = matches[0]
                    onResult(spokenText)
                    showDialog = false
                    speechRecognizer?.destroy()
                }
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })

        speechRecognizer?.startListening(intent)
    }

    fun stopListening() {
        speechRecognizer?.stopListening()
        speechRecognizer?.destroy()
        isListening = false
        statusText = "Tap to speak"
    }

    // Mic button
    Box(
        modifier = modifier
            .size(48.dp)
            .background(
                if (isListening) CriticalRed.copy(alpha = 0.15f)
                else UKZNBlue.copy(alpha = 0.1f),
                shape = RoundedCornerShape(14.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = {
                showDialog = true
                startListening()
            }
        ) {
            Icon(
                if (isListening) Icons.Filled.MicOff else Icons.Filled.Mic,
                contentDescription = "Voice input",
                tint = if (isListening) CriticalRed else UKZNBlue2,
                modifier = Modifier.size(22.dp)
            )
        }
    }

    // Listening dialog
    if (showDialog) {
        Dialog(onDismissRequest = {
            stopListening()
            showDialog = false
        }) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    // Header
                    Text(
                        "UKZN Voice Report",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0A0A2E)
                    )
                    Text(
                        "Speak your emergency clearly",
                        fontSize = 13.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )

                    // Animated mic
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .then(
                                if (isListening) Modifier.scale(pulseScale)
                                else Modifier
                            )
                            .background(
                                Brush.radialGradient(
                                    colors = if (isListening) listOf(
                                        CriticalRed.copy(alpha = 0.2f),
                                        CriticalRed.copy(alpha = 0.05f)
                                    ) else listOf(
                                        UKZNBlue.copy(alpha = 0.15f),
                                        UKZNBlue.copy(alpha = 0.05f)
                                    )
                                ),
                                shape = RoundedCornerShape(50)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(70.dp)
                                .background(
                                    if (isListening) CriticalRed
                                    else UKZNBlue,
                                    shape = RoundedCornerShape(50)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                if (isListening) Icons.Filled.Mic
                                else Icons.Filled.MicNone,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }

                    // Status text
                    Text(
                        statusText,
                        fontSize = 14.sp,
                        color = if (isListening) CriticalRed else Color.Gray,
                        fontWeight = if (isListening) FontWeight.Bold
                        else FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )

                    // Example prompts
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = UKZNBlue.copy(alpha = 0.05f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                "Example phrases:",
                                fontSize = 11.sp,
                                color = UKZNBlue,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "\"Fire in the Engineering Block\"",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                            Text(
                                "\"Robbery at the parking lot\"",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                            Text(
                                "\"Injured student near the library\"",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    }

                    // Cancel button
                    OutlinedButton(
                        onClick = {
                            stopListening()
                            showDialog = false
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = CriticalRed
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            Icons.Filled.Close,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Cancel", fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}