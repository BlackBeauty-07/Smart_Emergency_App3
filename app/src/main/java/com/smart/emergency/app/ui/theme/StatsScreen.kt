package com.smart.emergency.app.ui.theme

import androidx.compose.animation.core.*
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smart.emergency.app.data.Incident

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen(
    incidents: List<Incident>,
    onBack: () -> Unit,
    isDarkMode: Boolean = false
) {
    val bgColor = if (isDarkMode) Color(0xFF050A18) else Color(0xFFF4F6FB)
    val cardColor = if (isDarkMode) Color(0xFF0D1628) else Color(0xFFF8FAFF)
    val textColor = if (isDarkMode) Color.White else Color(0xFF0A0A2E)
    val subTextColor = if (isDarkMode) Color.White.copy(alpha = 0.5f) else Color(0xFF6B7280)
    val dividerColor = if (isDarkMode) Color(0xFF1E3A6E) else Color(0xFFDDE3F0)

    val total = incidents.size
    val critical = incidents.count { it.severity == "Critical" }
    val moderate = incidents.count { it.severity == "Moderate" }
    val low = incidents.count { it.severity == "Low" }
    val resolved = incidents.count { it.status == "resolved" }
    val active = incidents.count { it.status == "active" }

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
                            "Campus Statistics",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        },
        containerColor = bgColor
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Summary cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ProfSummaryCard(
                    icon = Icons.Outlined.Assignment,
                    label = "Total",
                    count = total,
                    color = UKZNBlue2,
                    cardColor = cardColor,
                    textColor = textColor,
                    modifier = Modifier.weight(1f)
                )
                ProfSummaryCard(
                    icon = Icons.Filled.CheckCircle,
                    label = "Resolved",
                    count = resolved,
                    color = SafeGreen,
                    cardColor = cardColor,
                    textColor = textColor,
                    modifier = Modifier.weight(1f)
                )
                ProfSummaryCard(
                    icon = Icons.Filled.Warning,
                    label = "Active",
                    count = active,
                    color = CriticalRed,
                    cardColor = cardColor,
                    textColor = textColor,
                    modifier = Modifier.weight(1f)
                )
            }

            // Severity breakdown
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = cardColor),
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
                                Icons.Outlined.BarChart,
                                contentDescription = null,
                                tint = UKZNBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Text(
                            "Severity Breakdown",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = textColor
                        )
                    }
                    HorizontalDivider(color = dividerColor)
                    ProfSeverityBar(
                        icon = Icons.Filled.Warning,
                        label = "Critical",
                        count = critical,
                        total = total,
                        color = CriticalRed,
                        textColor = textColor,
                        subTextColor = subTextColor
                    )
                    ProfSeverityBar(
                        icon = Icons.Filled.Error,
                        label = "Moderate",
                        count = moderate,
                        total = total,
                        color = ModerateAmber,
                        textColor = textColor,
                        subTextColor = subTextColor
                    )
                    ProfSeverityBar(
                        icon = Icons.Filled.Info,
                        label = "Low",
                        count = low,
                        total = total,
                        color = SafeGreen,
                        textColor = textColor,
                        subTextColor = subTextColor
                    )
                }
            }

            // Resolution rate
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = cardColor),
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
                                Icons.Outlined.TrendingUp,
                                contentDescription = null,
                                tint = UKZNBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Text(
                            "Resolution Rate",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = textColor
                        )
                    }
                    HorizontalDivider(color = dividerColor)
                    ProfSeverityBar(
                        icon = Icons.Filled.CheckCircle,
                        label = "Resolved",
                        count = resolved,
                        total = total,
                        color = SafeGreen,
                        textColor = textColor,
                        subTextColor = subTextColor
                    )
                    ProfSeverityBar(
                        icon = Icons.Filled.RadioButtonChecked,
                        label = "Active",
                        count = active,
                        total = total,
                        color = CriticalRed,
                        textColor = textColor,
                        subTextColor = subTextColor
                    )
                }
            }

            // AI Insight card
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF003B8E)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(
                                    UKZNGold.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.Psychology,
                                contentDescription = null,
                                tint = UKZNGold,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Column {
                            Text(
                                "AI Campus Insights",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                "UKZN Westville Safety AI",
                                fontSize = 10.sp,
                                color = UKZNGold.copy(alpha = 0.7f)
                            )
                        }
                    }

                    HorizontalDivider(color = Color(0xFF1E3A6E))

                    val insight = when {
                        total == 0 ->
                            "Campus is clear. No incidents reported at Westville."
                        critical > moderate && critical > low ->
                            "High volume of critical incidents on campus. Immediate security attention required."
                        resolved > active ->
                            "Great progress. Security team is responding well — more incidents resolved than active."
                        active > resolved ->
                            "$active active incidents require attention from campus security."
                        else ->
                            "Campus incident levels are stable and being monitored."
                    }

                    Text(
                        insight,
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.85f),
                        lineHeight = 20.sp
                    )

                    if (total > 0) {
                        val percentage = (resolved.toFloat() / total * 100).toInt()
                        Surface(
                            color = if (percentage >= 50)
                                SafeGreen.copy(alpha = 0.2f)
                            else CriticalRed.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(
                                    horizontal = 12.dp, vertical = 8.dp
                                ),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    if (percentage >= 50)
                                        Icons.Filled.CheckCircle
                                    else Icons.Filled.Warning,
                                    contentDescription = null,
                                    tint = if (percentage >= 50)
                                        Color(0xFF4ade80) else CriticalRed,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    "Resolution rate: $percentage%",
                                    fontSize = 13.sp,
                                    color = if (percentage >= 50)
                                        Color(0xFF4ade80) else CriticalRed,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Recent locations
            if (incidents.isNotEmpty()) {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = cardColor),
                    elevation = CardDefaults.cardElevation(2.dp),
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
                                    Icons.Outlined.LocationOn,
                                    contentDescription = null,
                                    tint = UKZNBlue,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                "Recent Campus Locations",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = textColor
                            )
                        }
                        HorizontalDivider(color = dividerColor)
                        incidents.take(5).forEach { incident ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    val sColor = when (incident.severity) {
                                        "Critical" -> CriticalRed
                                        "Moderate" -> ModerateAmber
                                        else -> SafeGreen
                                    }
                                    val sIcon = when (incident.severity) {
                                        "Critical" -> Icons.Filled.Warning
                                        "Moderate" -> Icons.Filled.Error
                                        else -> Icons.Filled.Info
                                    }
                                    Icon(
                                        sIcon,
                                        contentDescription = null,
                                        tint = sColor,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        incident.location,
                                        fontSize = 13.sp,
                                        color = textColor,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                                Surface(
                                    color = if (incident.status == "resolved")
                                        SafeGreen.copy(alpha = 0.1f)
                                    else CriticalRed.copy(alpha = 0.1f),
                                    shape = RoundedCornerShape(999.dp)
                                ) {
                                    Text(
                                        incident.status,
                                        fontSize = 10.sp,
                                        color = if (incident.status == "resolved")
                                            SafeGreen else CriticalRed,
                                        modifier = Modifier.padding(
                                            horizontal = 8.dp, vertical = 3.dp
                                        ),
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun ProfSummaryCard(
    icon: ImageVector,
    label: String,
    count: Int,
    color: Color,
    cardColor: Color,
    textColor: Color,
    modifier: Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(
                        color.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                count.toString(),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                label,
                fontSize = 11.sp,
                color = textColor.copy(alpha = 0.5f)
            )
        }
    }
}

@Composable
fun ProfSeverityBar(
    icon: ImageVector,
    label: String,
    count: Int,
    total: Int,
    color: Color,
    textColor: Color,
    subTextColor: Color
) {
    val percentage = if (total > 0) count.toFloat() / total else 0f
    val animatedWidth by animateFloatAsState(
        targetValue = percentage,
        animationSpec = tween(durationMillis = 1000, easing = EaseOut),
        label = "bar"
    )

    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    label,
                    fontSize = 13.sp,
                    color = textColor,
                    fontWeight = FontWeight.Medium
                )
            }
            Text(
                "$count (${(percentage * 100).toInt()}%)",
                fontSize = 12.sp,
                color = subTextColor
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(color.copy(alpha = 0.12f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedWidth)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(999.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(color, UKZNGold.copy(alpha = 0.5f))
                        )
                    )
            )
        }
    }
}