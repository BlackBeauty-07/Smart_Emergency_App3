package com.smart.emergency.app.ui.theme

import androidx.compose.foundation.Image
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.BorderStroke
import coil.compose.rememberAsyncImagePainter
import com.smart.emergency.app.data.Incident
import com.smart.emergency.app.data.UserRepository
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncidentDetailScreen(
    incident: Incident,
    onBack: () -> Unit,
    onResolve: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onConfirm: () -> Unit,
    onFalseReport: () -> Unit
) {
    val severityColor = when (incident.severity) {
        "Critical" -> CriticalRed
        "Moderate" -> ModerateAmber
        else -> SafeGreen
    }

    val severityIcon = when (incident.severity) {
        "Critical" -> Icons.Filled.Warning
        "Moderate" -> Icons.Filled.Error
        else -> Icons.Filled.Info
    }

    // ADDED
    val context = androidx.compose.ui.platform.LocalContext.current
    val studentNumber = UserRepository.getLoggedInUser(context)
    val hasVoted = UserRepository.hasVoted(context, studentNumber, incident.id)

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
                            "Incident Details",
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

            // Severity header card
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF003B8E)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFF003B8E),
                                    severityColor.copy(alpha = 0.5f)
                                )
                            )
                        )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(
                                    severityColor.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(16.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                severityIcon,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {

                            Surface(
                                color = severityColor.copy(alpha = 0.25f),
                                shape = RoundedCornerShape(999.dp)
                            ) {
                                Text(
                                    incident.severity,
                                    modifier = Modifier.padding(
                                        horizontal = 10.dp,
                                        vertical = 3.dp
                                    ),
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                incident.title,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    Icons.Outlined.LocationOn,
                                    contentDescription = null,
                                    tint = UKZNGold.copy(alpha = 0.8f),
                                    modifier = Modifier.size(13.dp)
                                )

                                Text(
                                    incident.location,
                                    fontSize = 12.sp,
                                    color = UKZNGold.copy(alpha = 0.8f)
                                )
                            }
                        }
                    }
                }
            }

            // Details card
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF8FAFF)
                ),
                elevation = CardDefaults.cardElevation(2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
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
                                Icons.Outlined.Assignment,
                                contentDescription = null,
                                tint = UKZNBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Text(
                            "Report Information",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0A0A2E)
                        )
                    }

                    HorizontalDivider(color = Color(0xFFDDE3F0))

                    ProfDetailRow(
                        icon = Icons.Outlined.Description,
                        label = "Description",
                        value = incident.description
                    )

                    ProfDetailRow(
                        icon = Icons.Outlined.LocationOn,
                        label = "Campus Location",
                        value = incident.location
                    )

                    ProfDetailRow(
                        icon = Icons.Outlined.PriorityHigh,
                        label = "Severity",
                        value = incident.severity,
                        valueColor = severityColor
                    )

                    ProfDetailRow(
                        icon = Icons.Outlined.RadioButtonChecked,
                        label = "Status",
                        value = if (incident.status == "resolved")
                            "Resolved"
                        else
                            "Active",
                        valueColor = if (incident.status == "resolved")
                            SafeGreen
                        else
                            CriticalRed
                    )
                }
            }

            // Photo Evidence
            if (incident.imageUri.isNotEmpty()) {

                val imageFile = File(incident.imageUri)

                if (imageFile.exists()) {

                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFF8FAFF)
                        ),
                        elevation = CardDefaults.cardElevation(2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Column(modifier = Modifier.padding(16.dp)) {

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

                            Spacer(modifier = Modifier.height(10.dp))

                            Image(
                                painter = rememberAsyncImagePainter(imageFile),
                                contentDescription = "Evidence photo",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .clip(RoundedCornerShape(12.dp)),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                }
            }

            // AI Classification card
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF003B8E)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {

                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(
                                UKZNGold.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(14.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Filled.Psychology,
                            contentDescription = null,
                            tint = UKZNGold,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {

                        Text(
                            "AI Classification",
                            fontSize = 11.sp,
                            color = UKZNGold,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            when (incident.severity) {
                                "Critical" -> "Immediate response required"
                                "Moderate" -> "Response recommended"
                                else -> "Monitor situation"
                            },
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = severityColor
                        )

                        Text(
                            "UKZN Campus Safety AI",
                            fontSize = 10.sp,
                            color = Color.White.copy(alpha = 0.4f)
                        )
                    }
                }
            }

            // Verification Card
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF8FAFF)
                ),
                elevation = CardDefaults.cardElevation(2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(modifier = Modifier.padding(16.dp)) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .background(
                                    Color(0xFF7C3AED).copy(alpha = 0.1f),
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.VerifiedUser,
                                contentDescription = null,
                                tint = Color(0xFF7C3AED),
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Column {

                            Text(
                                "Community Verification",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0A0A2E)
                            )

                            Text(
                                if (incident.confirmCount >= 3)
                                    "✅ Verified by community"
                                else
                                    "${incident.confirmCount}/3 confirmations needed",
                                fontSize = 12.sp,
                                color = if (incident.confirmCount >= 3)
                                    SafeGreen
                                else
                                    Color.Gray
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // UPDATED BUTTON SECTION

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {

                        // Confirm button
                        Button(
                            onClick = onConfirm,
                            enabled = !hasVoted,
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SafeGreen,
                                disabledContainerColor = SafeGreen.copy(alpha = 0.4f)
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {

                            Icon(
                                Icons.Filled.ThumbUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )

                            Spacer(modifier = Modifier.width(6.dp))

                            Text(
                                if (hasVoted)
                                    "Confirmed ✓"
                                else
                                    "Confirm (${incident.confirmCount})",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        // False report button
                        OutlinedButton(
                            onClick = onFalseReport,
                            enabled = !hasVoted,
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = CriticalRed,
                                disabledContentColor = CriticalRed.copy(alpha = 0.4f)
                            ),
                            border = BorderStroke(
                                1.dp,
                                if (hasVoted)
                                    CriticalRed.copy(alpha = 0.2f)
                                else
                                    CriticalRed.copy(alpha = 0.5f)
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {

                            Icon(
                                Icons.Filled.ThumbDown,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )

                            Spacer(modifier = Modifier.width(6.dp))

                            Text(
                                "False (${incident.falseReportCount})",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Edit button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(UKZNBlue, UKZNBlue2)
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Button(
                    onClick = onEdit,
                    modifier = Modifier.fillMaxSize(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(14.dp),
                    elevation = ButtonDefaults.buttonElevation(0.dp)
                ) {

                    Icon(
                        Icons.Filled.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        "Edit Incident",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            // Resolve button
            if (incident.status != "resolved") {

                Button(
                    onClick = {
                        onResolve()
                        onBack()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SafeGreen
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {

                    Icon(
                        Icons.Filled.CheckCircle,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        "Mark as Resolved",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Delete button
            OutlinedButton(
                onClick = {
                    onDelete()
                    onBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = CriticalRed
                ),
                border = ButtonDefaults.outlinedButtonBorder.copy(
                    brush = Brush.linearGradient(
                        colors = listOf(CriticalRed, CriticalRed)
                    )
                ),
                shape = RoundedCornerShape(14.dp)
            ) {

                Icon(
                    Icons.Outlined.DeleteOutline,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    "Delete Report",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun ProfDetailRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    valueColor: Color = Color(0xFF0A0A2E)
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Box(
            modifier = Modifier
                .size(34.dp)
                .background(
                    UKZNBlue.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(10.dp)
                ),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                icon,
                contentDescription = null,
                tint = UKZNBlue,
                modifier = Modifier.size(18.dp)
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {

            Text(
                label,
                fontSize = 11.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Medium
            )

            Text(
                value,
                fontSize = 14.sp,
                color = valueColor,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}