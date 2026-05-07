package com.smart.emergency.app.ui.theme

import android.net.Uri
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smart.emergency.app.viewmodel.IncidentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(
    viewModel: IncidentViewModel,
    onBack: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var detectedSeverity by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(Color(0xFF020C24), Color(0xFF003B8E))
                        )
                    )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(UKZNGold, UKZNGoldLight, UKZNGold)
                            )
                        )
                        .align(Alignment.BottomCenter)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = UKZNGold
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                UKZNGold.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(10.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Filled.School,
                            contentDescription = null,
                            tint = UKZNGold,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Column {
                        Text(
                            "UKZN WESTVILLE",
                            fontSize = 9.sp,
                            color = UKZNGold,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        Text(
                            "Report Emergency",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        },
        containerColor = Color(0xFFF4F6FB)
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // GPS Card
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF003B8E)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .background(
                                UKZNGold.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Filled.MyLocation,
                            contentDescription = null,
                            tint = UKZNGold,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            "Westville Campus",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            "GPS: -29.8668°, 30.9801°",
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.6f)
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Surface(
                        color = Color(0xFF4ade80).copy(alpha = 0.2f),
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(
                                horizontal = 8.dp, vertical = 4.dp
                            ),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .background(
                                        Color(0xFF4ade80),
                                        shape = RoundedCornerShape(999.dp)
                                    )
                            )
                            Text(
                                "Live",
                                fontSize = 10.sp,
                                color = Color(0xFF4ade80),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Voice Recognition Banner
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = UKZNBlue.copy(alpha = 0.06f)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                UKZNBlue.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(10.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Filled.RecordVoiceOver,
                            contentDescription = null,
                            tint = UKZNBlue2,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Voice Reporting",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = UKZNBlue
                        )
                        Text(
                            "Tap the mic icon to speak your emergency",
                            fontSize = 11.sp,
                            color = UKZNBlue.copy(alpha = 0.6f)
                        )
                    }
                    Icon(
                        Icons.Filled.Mic,
                        contentDescription = null,
                        tint = UKZNGold,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Form Card
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF8FAFF)
                ),
                elevation = CardDefaults.cardElevation(3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .background(
                                    UKZNBlue.copy(alpha = 0.1f),
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Outlined.EditNote,
                                contentDescription = null,
                                tint = UKZNBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Text(
                            "Incident Details",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0A0A2E)
                        )
                    }

                    // Title with voice button
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            "Title",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF003B8E)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = title,
                                onValueChange = {
                                    title = it
                                    detectedSeverity = viewModel.classifySeverity(
                                        it, description
                                    )
                                },
                                placeholder = {
                                    Text(
                                        "e.g. Fire near Engineering Block",
                                        fontSize = 13.sp,
                                        color = Color(0xFF9AA5B4)
                                    )
                                },
                                modifier = Modifier.weight(1f),
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = UKZNBlue2,
                                    unfocusedBorderColor = Color(0xFFBBC8DC),
                                    focusedContainerColor = Color.White,
                                    unfocusedContainerColor = Color(0xFFF8FAFF),
                                    focusedTextColor = Color(0xFF0A0A2E),
                                    unfocusedTextColor = Color(0xFF0A0A2E),
                                    cursorColor = UKZNBlue2
                                )
                            )
                            // Voice mic button for title
                            VoiceMicButton(
                                onResult = { spokenText ->
                                    title = spokenText
                                    detectedSeverity = viewModel.classifySeverity(
                                        spokenText, description
                                    )
                                }
                            )
                        }
                    }

                    // Description with voice button
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            "Description",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF003B8E)
                        )
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = description,
                                onValueChange = {
                                    description = it
                                    detectedSeverity = viewModel.classifySeverity(
                                        title, it
                                    )
                                },
                                placeholder = {
                                    Text(
                                        "Describe what you observed on campus...",
                                        fontSize = 13.sp,
                                        color = Color(0xFF9AA5B4)
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(100.dp),
                                singleLine = false,
                                maxLines = 4,
                                shape = RoundedCornerShape(12.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = UKZNBlue2,
                                    unfocusedBorderColor = Color(0xFFBBC8DC),
                                    focusedContainerColor = Color.White,
                                    unfocusedContainerColor = Color(0xFFF8FAFF),
                                    focusedTextColor = Color(0xFF0A0A2E),
                                    unfocusedTextColor = Color(0xFF0A0A2E),
                                    cursorColor = UKZNBlue2
                                )
                            )
                            // Voice mic button for description
                            VoiceMicButton(
                                onResult = { spokenText ->
                                    description = spokenText
                                    detectedSeverity = viewModel.classifySeverity(
                                        title, spokenText
                                    )
                                }
                            )
                        }
                    }

                    // Campus Location with voice button
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            "Campus Location",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF003B8E)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = location,
                                onValueChange = { location = it },
                                placeholder = {
                                    Text(
                                        "e.g. Block A, Library, Sports Centre",
                                        fontSize = 13.sp,
                                        color = Color(0xFF9AA5B4)
                                    )
                                },
                                modifier = Modifier.weight(1f),
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = UKZNBlue2,
                                    unfocusedBorderColor = Color(0xFFBBC8DC),
                                    focusedContainerColor = Color.White,
                                    unfocusedContainerColor = Color(0xFFF8FAFF),
                                    focusedTextColor = Color(0xFF0A0A2E),
                                    unfocusedTextColor = Color(0xFF0A0A2E),
                                    cursorColor = UKZNBlue2
                                )
                            )
                            // Voice mic button for location
                            VoiceMicButton(
                                onResult = { spokenText ->
                                    location = spokenText
                                }
                            )
                        }
                    }
                }
            }

            // AI Severity Card
            AnimatedVisibility(
                visible = detectedSeverity.isNotEmpty() && title.isNotEmpty(),
                enter = slideInVertically() + fadeIn(),
                exit = slideOutVertically() + fadeOut()
            ) {
                val severityColor = when (detectedSeverity) {
                    "Critical" -> CriticalRed
                    "Moderate" -> ModerateAmber
                    else -> SafeGreen
                }
                val severityIcon = when (detectedSeverity) {
                    "Critical" -> Icons.Filled.Warning
                    "Moderate" -> Icons.Filled.Error
                    else -> Icons.Filled.Info
                }
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = severityColor.copy(alpha = 0.08f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(
                                    severityColor.copy(alpha = 0.12f),
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                severityIcon,
                                contentDescription = null,
                                tint = severityColor,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    Icons.Filled.Psychology,
                                    contentDescription = null,
                                    tint = severityColor,
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    "AI Classification",
                                    fontSize = 11.sp,
                                    color = severityColor,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                when (detectedSeverity) {
                                    "Critical" -> "Critical — Immediate response required"
                                    "Moderate" -> "Moderate — Response recommended"
                                    else -> "Low — Monitor situation"
                                },
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = severityColor
                            )
                        }
                    }
                }
            }

            // Photo Card
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF8FAFF)
                ),
                elevation = CardDefaults.cardElevation(3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .background(
                                    UKZNBlue.copy(alpha = 0.1f),
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Outlined.PhotoCamera,
                                contentDescription = null,
                                tint = UKZNBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Text(
                            "Photo Evidence",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0A0A2E)
                        )
                    }
                    ImagePickerBox(
                        imageUri = imageUri,
                        onImageSelected = { uri -> imageUri = uri }
                    )
                }
            }

            // Submit button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(UKZNBlue, UKZNBlue2)
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = {
                        if (title.isNotBlank() && location.isNotBlank()) {
                            val severity = viewModel.classifySeverity(title, description)
                            viewModel.addIncident(
                                title = title,
                                description = description,
                                location = location,
                                severity = severity,
                                imageUri = imageUri?.toString() ?: ""
                            )
                            onBack()
                        }
                    },
                    modifier = Modifier.fillMaxSize(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(16.dp),
                    elevation = ButtonDefaults.buttonElevation(0.dp)
                ) {
                    Icon(
                        Icons.Filled.Send,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Submit Emergency Report",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        letterSpacing = 0.5.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun FormField(
    label: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    singleLine: Boolean = true,
    modifier: Modifier = Modifier
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF003B8E)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    placeholder,
                    fontSize = 13.sp,
                    color = Color(0xFF9AA5B4)
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .then(modifier),
            singleLine = singleLine,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = UKZNBlue2,
                unfocusedBorderColor = Color(0xFFBBC8DC),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color(0xFFF8FAFF),
                focusedTextColor = Color(0xFF0A0A2E),
                unfocusedTextColor = Color(0xFF0A0A2E),
                cursorColor = UKZNBlue2
            )
        )
    }
}