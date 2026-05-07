package com.smart.emergency.app.ui.theme

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smart.emergency.app.data.Incident
import com.smart.emergency.app.data.UserRepository
import com.smart.emergency.app.viewmodel.IncidentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncidentListScreen(
    viewModel: IncidentViewModel,
    onAddClick: () -> Unit,
    onLogout: () -> Unit,
    isDarkMode: Boolean = false,
    onToggleDarkMode: () -> Unit = {}
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val incidents by viewModel.incidents.collectAsState()
    var selectedIncident by remember { mutableStateOf<Incident?>(null) }
    var editIncident by remember { mutableStateOf<Incident?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    var showStats by remember { mutableStateOf(false) }
    var showChat by remember { mutableStateOf(false) }

    val filteredIncidents = incidents.filter { incident ->
        val matchesSearch = incident.title.contains(searchQuery, ignoreCase = true) ||
                incident.description.contains(searchQuery, ignoreCase = true) ||
                incident.location.contains(searchQuery, ignoreCase = true)
        val matchesFilter = when (selectedFilter) {
            "Critical" -> incident.severity == "Critical"
            "Moderate" -> incident.severity == "Moderate"
            "Low" -> incident.severity == "Low"
            "Resolved" -> incident.status == "resolved"
            "Active" -> incident.status == "active"
            "Verified" -> incident.confirmCount >= 3
            else -> true
        }
        matchesSearch && matchesFilter
    }

    if (showChat) {
        ChatBotScreen(onBack = { showChat = false })
        return
    }

    if (showStats) {
        StatsScreen(
            incidents = incidents,
            onBack = { showStats = false },
            isDarkMode = isDarkMode
        )
        return
    }

    editIncident?.let { incident ->
        EditIncidentScreen(
            incident = incident,
            viewModel = viewModel,
            onBack = { editIncident = null }
        )
        return
    }

    selectedIncident?.let { incident ->
        val latestIncident = incidents.find { it.id == incident.id } ?: incident
        IncidentDetailScreen(
            incident = latestIncident,
            onBack = { selectedIncident = null },
            onResolve = { viewModel.resolveIncident(latestIncident) },
            onDelete = {
                viewModel.deleteIncident(latestIncident)
                selectedIncident = null
            },
            onEdit = {
                editIncident = latestIncident
                selectedIncident = null
            },
            onConfirm = { viewModel.confirmIncident(context, latestIncident) },
            onFalseReport = { viewModel.falseReportIncident(context, latestIncident) }
        )
        return
    }

    val bgColor = if (isDarkMode) Color(0xFF050A18) else Color(0xFFF4F6FB)
    val cardColor = if (isDarkMode) Color(0xFF0D1628) else Color.White
    val textColor = if (isDarkMode) Color.White else Color(0xFF0A0A2E)
    val subTextColor = if (isDarkMode) Color.White.copy(alpha = 0.5f) else Color(0xFF6B7280)
    val borderColor = if (isDarkMode) Color(0xFF1E3A6E) else Color(0xFFE5E9F0)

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
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    UKZNGold.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.School,
                                contentDescription = null,
                                tint = UKZNGold,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Column {
                            Text(
                                "UKZN WESTVILLE",
                                fontSize = 10.sp,
                                color = UKZNGold,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp
                            )
                            Text(
                                "Emergency Response",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { showChat = true }) {
                            Icon(
                                Icons.Filled.SmartToy,
                                contentDescription = "AI Assistant",
                                tint = UKZNGold,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        IconButton(onClick = { showStats = true }) {
                            Icon(
                                Icons.Outlined.BarChart,
                                contentDescription = "Stats",
                                tint = Color.White.copy(alpha = 0.8f),
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        IconButton(onClick = onToggleDarkMode) {
                            Icon(
                                if (isDarkMode) Icons.Filled.LightMode
                                else Icons.Filled.DarkMode,
                                contentDescription = "Toggle theme",
                                tint = Color.White.copy(alpha = 0.8f),
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        TextButton(onClick = {
                            UserRepository.clearLoggedInUser(context)
                            onLogout()
                        }) {
                            Text(
                                "Logout",
                                color = UKZNGold,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddClick,
                containerColor = UKZNGold,
                contentColor = Color(0xFF003B8E),
                shape = RoundedCornerShape(16.dp),
                icon = {
                    Icon(
                        Icons.Filled.Add,
                        contentDescription = "Report",
                        modifier = Modifier.size(22.dp)
                    )
                },
                text = {
                    Text(
                        "Report",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            )
        },
        containerColor = bgColor
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ProfStatCard(
                    label = "Critical",
                    count = incidents.count { it.severity == "Critical" && it.status == "active" },
                    color = CriticalRed,
                    icon = Icons.Filled.Warning,
                    modifier = Modifier.weight(1f),
                    cardColor = cardColor,
                    textColor = textColor
                )
                ProfStatCard(
                    label = "Moderate",
                    count = incidents.count { it.severity == "Moderate" && it.status == "active" },
                    color = ModerateAmber,
                    icon = Icons.Filled.Error,
                    modifier = Modifier.weight(1f),
                    cardColor = cardColor,
                    textColor = textColor
                )
                ProfStatCard(
                    label = "Low",
                    count = incidents.count { it.severity == "Low" && it.status == "active" },
                    color = SafeGreen,
                    icon = Icons.Filled.Info,
                    modifier = Modifier.weight(1f),
                    cardColor = cardColor,
                    textColor = textColor
                )
                ProfStatCard(
                    label = "Total",
                    count = incidents.size,
                    color = UKZNBlue2,
                    icon = Icons.Filled.List,
                    modifier = Modifier.weight(1f),
                    cardColor = cardColor,
                    textColor = textColor
                )
            }

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text("Search incidents...", fontSize = 13.sp, color = subTextColor)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = UKZNBlue2,
                    unfocusedBorderColor = borderColor,
                    unfocusedContainerColor = cardColor,
                    focusedContainerColor = cardColor,
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor
                ),
                leadingIcon = {
                    Icon(
                        Icons.Outlined.Search,
                        contentDescription = null,
                        tint = subTextColor,
                        modifier = Modifier.size(20.dp)
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(
                                Icons.Filled.Close,
                                contentDescription = null,
                                tint = subTextColor,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            )

            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val filters = listOf(
                    "All", "Critical", "Moderate", "Low", "Active", "Resolved", "Verified"
                )
                items(filters) { filter ->
                    val isSelected = selectedFilter == filter
                    val chipColor = when (filter) {
                        "Critical" -> CriticalRed
                        "Moderate" -> ModerateAmber
                        "Low" -> SafeGreen
                        "Active" -> UKZNBlue2
                        "Resolved" -> SafeGreen
                        "Verified" -> Color(0xFF7C3AED)
                        else -> UKZNBlue
                    }
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedFilter = filter },
                        label = {
                            Text(
                                filter,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = chipColor,
                            selectedLabelColor = Color.White,
                            containerColor = cardColor,
                            labelColor = subTextColor
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = borderColor,
                            selectedBorderColor = chipColor
                        ),
                        shape = RoundedCornerShape(999.dp)
                    )
                }
            }

            if (filteredIncidents.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .background(
                                    UKZNBlue.copy(alpha = 0.08f),
                                    shape = RoundedCornerShape(24.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                if (searchQuery.isNotEmpty() || selectedFilter != "All")
                                    Icons.Outlined.SearchOff
                                else Icons.Outlined.Shield,
                                contentDescription = null,
                                tint = UKZNBlue.copy(alpha = 0.4f),
                                modifier = Modifier.size(40.dp)
                            )
                        }
                        Text(
                            if (searchQuery.isNotEmpty() || selectedFilter != "All")
                                "No results found" else "Campus is clear",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = textColor
                        )
                        Text(
                            if (searchQuery.isNotEmpty() || selectedFilter != "All")
                                "Try a different search or filter"
                            else "Tap Report to submit an emergency",
                            fontSize = 13.sp,
                            color = subTextColor
                        )
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(bottom = 100.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(filteredIncidents, key = { it.id }) { incident ->
                        AnimatedVisibility(
                            visible = true,
                            enter = slideInVertically() + fadeIn()
                        ) {
                            ProfIncidentCard(
                                incident = incident,
                                onResolve = { viewModel.resolveIncident(incident) },
                                onDelete = { viewModel.deleteIncident(incident) },
                                onClick = { selectedIncident = incident },
                                onConfirm = { viewModel.confirmIncident(context, incident) },
                                onFalseReport = { viewModel.falseReportIncident(context, incident) },
                                isDarkMode = isDarkMode
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfStatCard(
    label: String,
    count: Int,
    color: Color,
    icon: ImageVector,
    modifier: Modifier,
    cardColor: Color = Color.White,
    textColor: Color = Color(0xFF0A0A2E)
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(count.toString(), fontWeight = FontWeight.Bold, fontSize = 20.sp, color = color)
            Text(label, fontSize = 10.sp, color = textColor.copy(alpha = 0.5f))
        }
    }
}

@Composable
fun ProfIncidentCard(
    incident: Incident,
    onResolve: () -> Unit,
    onDelete: () -> Unit,
    onClick: () -> Unit,
    onConfirm: () -> Unit,
    onFalseReport: () -> Unit,
    isDarkMode: Boolean = false
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val studentNumber = UserRepository.getLoggedInUser(context)
    val hasVoted = UserRepository.hasVoted(context, studentNumber, incident.id)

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
    val cardColor = if (isDarkMode) Color(0xFF0D1628) else Color.White
    val textColor = if (isDarkMode) Color.White else Color(0xFF0A0A2E)
    val subTextColor = if (isDarkMode) Color.White.copy(alpha = 0.5f) else Color(0xFF6B7280)
    val dividerColor = if (isDarkMode) Color(0xFF1E3A6E) else Color(0xFFF0F2F7)
    val isVerified = incident.confirmCount >= 3

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 5.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(severityColor, UKZNGold.copy(alpha = 0.4f))
                        )
                    )
            )

            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .background(
                                    severityColor.copy(alpha = 0.12f),
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                severityIcon,
                                contentDescription = null,
                                tint = severityColor,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Text(
                            incident.severity,
                            color = severityColor,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (isVerified) {
                            Surface(
                                color = Color(0xFF7C3AED).copy(alpha = 0.1f),
                                shape = RoundedCornerShape(999.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Icon(
                                        Icons.Filled.Verified,
                                        contentDescription = null,
                                        tint = Color(0xFF7C3AED),
                                        modifier = Modifier.size(11.dp)
                                    )
                                    Text(
                                        "Verified",
                                        fontSize = 10.sp,
                                        color = Color(0xFF7C3AED),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Surface(
                        color = if (incident.status == "resolved")
                            SafeGreen.copy(alpha = 0.1f)
                        else CriticalRed.copy(alpha = 0.08f),
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .background(
                                        if (incident.status == "resolved") SafeGreen else CriticalRed,
                                        shape = RoundedCornerShape(999.dp)
                                    )
                            )
                            Text(
                                if (incident.status == "resolved") "Resolved" else "Active",
                                color = if (incident.status == "resolved") SafeGreen else CriticalRed,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(incident.title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = textColor)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    incident.description,
                    fontSize = 13.sp,
                    color = subTextColor,
                    maxLines = 2,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        Icons.Outlined.LocationOn,
                        contentDescription = null,
                        tint = UKZNBlue2,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        incident.location,
                        fontSize = 12.sp,
                        color = UKZNBlue2,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = dividerColor)
                Spacer(modifier = Modifier.height(10.dp))

                // Verification row — buttons disabled if already voted
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onConfirm,
                        enabled = !hasVoted,
                        modifier = Modifier.height(32.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = SafeGreen,
                            disabledContentColor = SafeGreen.copy(alpha = 0.4f)
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (hasVoted) SafeGreen.copy(alpha = 0.2f)
                            else SafeGreen.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Filled.ThumbUp, contentDescription = null, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Confirm ${incident.confirmCount}", fontSize = 11.sp)
                    }

                    OutlinedButton(
                        onClick = onFalseReport,
                        enabled = !hasVoted,
                        modifier = Modifier.height(32.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = CriticalRed,
                            disabledContentColor = CriticalRed.copy(alpha = 0.4f)
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (hasVoted) CriticalRed.copy(alpha = 0.2f)
                            else CriticalRed.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Filled.ThumbDown, contentDescription = null, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("False ${incident.falseReportCount}", fontSize = 11.sp)
                    }

                    if (hasVoted) {
                        Text(
                            "✓ Voted",
                            fontSize = 11.sp,
                            color = subTextColor,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                HorizontalDivider(color = dividerColor)
                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (incident.status != "resolved") {
                        Button(
                            onClick = onResolve,
                            modifier = Modifier.height(34.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SafeGreen),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Resolve", fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                    OutlinedButton(
                        onClick = onDelete,
                        modifier = Modifier.height(34.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = CriticalRed),
                        border = BorderStroke(1.dp, CriticalRed.copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Outlined.DeleteOutline, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Delete", fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text("View", fontSize = 11.sp, color = subTextColor)
                        Icon(
                            Icons.Filled.ChevronRight,
                            contentDescription = null,
                            tint = subTextColor,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }
        }
    }
}