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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smart.emergency.app.data.ImageHelper
import com.smart.emergency.app.data.Incident
import com.smart.emergency.app.viewmodel.IncidentViewModel
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditIncidentScreen(
    incident: Incident,
    viewModel: IncidentViewModel,
    onBack: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var title by remember { mutableStateOf(incident.title) }
    var description by remember { mutableStateOf(incident.description) }
    var location by remember { mutableStateOf(incident.location) }
    var detectedSeverity by remember { mutableStateOf(incident.severity) }
    var imageUri by remember {
        mutableStateOf<Uri?>(
            if (incident.imageUri.isNotEmpty()) Uri.parse(incident.imageUri) else null
        )
    }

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
                        Text("🎓", fontSize = 16.sp)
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
                            "Edit Incident",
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
            // Info banner
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = UKZNBlue.copy(alpha = 0.08f)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("✏️", fontSize = 20.sp)
                    Column {
                        Text(
                            "Editing Incident",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = UKZNBlue
                        )
                        Text(
                            incident.title,
                            fontSize = 12.sp,
                            color = UKZNBlue.copy(alpha = 0.7f)
                        )
                    }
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
                            Text("📝", fontSize = 14.sp)
                        }
                        Text(
                            "Update Incident Details",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0A0A2E)
                        )
                    }

                    FormField(
                        label = "Title",
                        value = title,
                        placeholder = "e.g. Fire near Engineering Block",
                        onValueChange = {
                            title = it
                            detectedSeverity = viewModel.classifySeverity(it, description)
                        }
                    )
                    FormField(
                        label = "Description",
                        value = description,
                        placeholder = "Describe what you observed on campus...",
                        onValueChange = {
                            description = it
                            detectedSeverity = viewModel.classifySeverity(title, it)
                        },
                        singleLine = false,
                        modifier = Modifier.height(100.dp)
                    )
                    FormField(
                        label = "Campus Location",
                        value = location,
                        placeholder = "e.g. Block A, Library, Sports Centre",
                        onValueChange = { location = it }
                    )
                }
            }

            // AI Severity Card
            AnimatedVisibility(
                visible = title.isNotEmpty(),
                enter = slideInVertically() + fadeIn(),
                exit = slideOutVertically() + fadeOut()
            ) {
                val severityColor = when (detectedSeverity) {
                    "Critical" -> CriticalRed
                    "Moderate" -> ModerateAmber
                    else -> SafeGreen
                }
                val severityEmoji = when (detectedSeverity) {
                    "Critical" -> "🔴"
                    "Moderate" -> "🟡"
                    else -> "🟢"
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
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(severityEmoji, fontSize = 30.sp)
                        Column {
                            Text(
                                "🤖 AI Reclassification",
                                fontSize = 11.sp,
                                color = severityColor,
                                fontWeight = FontWeight.Bold
                            )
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
                            Text("📷", fontSize = 14.sp)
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

            // Save button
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

                            // If a new image was selected, save permanently
                            // If no new image, keep the existing permanent path
                            val permanentImagePath = if (imageUri != null) {
                                val uriString = imageUri.toString()
                                if (uriString.startsWith("/")) {
                                    uriString // Already a permanent file path, keep it
                                } else {
                                    ImageHelper.saveImagePermanently(context, imageUri!!) // New Uri, save it
                                }
                            } else {
                                incident.imageUri // No image, keep original
                            }

                            viewModel.updateIncident(
                                incident.copy(
                                    title = title,
                                    description = description,
                                    location = location,
                                    severity = detectedSeverity,
                                    imageUri = permanentImagePath
                                )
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
                    Text(
                        "💾  Save Changes",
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