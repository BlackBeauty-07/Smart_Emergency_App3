package com.smart.emergency.app.ui.theme

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatBotScreen(onBack: () -> Unit) {
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    var inputText by remember { mutableStateOf("") }
    var isTyping by remember { mutableStateOf(false) }

    val messages = remember {
        mutableStateListOf(
            ChatMessage(
                "Hello! I'm UKZN SafetyAI, your campus emergency assistant. I can help you with:\n\n• Emergency procedures\n• Campus safety information\n• Incident reporting guidance\n• Security contacts\n\nHow can I help you today?",
                isUser = false,
                timestamp = "Now"
            )
        )
    }

    fun getBotResponse(input: String): String {
        val text = input.lowercase().trim()
        return when {
            text.contains("contact") || text.contains("number") ||
                    text.contains("call") || text.contains("phone") ->
                "📞 UKZN Westville Emergency Contacts:\n\n• Campus Security: 031 260 7456\n• Medical Emergency: 031 260 7911\n• Student Counselling: 031 260 2414\n• Fire Emergency: 10111\n• Ambulance: 10177\n• SAPS: 10111\n\nFor immediate danger, call 10111 first!"

            text.contains("fire") ->
                "🔥 Fire Emergency Protocol:\n\n1. Activate the nearest fire alarm\n2. Call Campus Security: 031 260 7456\n3. Evacuate the building immediately\n4. Use stairs — NOT elevators\n5. Meet at the designated assembly point\n6. Do not re-enter until cleared by security\n\nAssembly points are marked with green signs outside each building."

            text.contains("medical") || text.contains("injured") ||
                    text.contains("hurt") || text.contains("ambulance") ->
                "🏥 Medical Emergency Protocol:\n\n1. Call Campus Medical: 031 260 7911\n2. Do not move the injured person\n3. Keep them calm and comfortable\n4. Send someone to guide the ambulance\n5. Clear the area of bystanders\n\nCampus clinic: Student Services Building\nHours: Mon–Fri 08:00–16:30"

            text.contains("robbery") || text.contains("gun") ||
                    text.contains("armed") || text.contains("theft") ||
                    text.contains("stolen") ->
                "🚨 Armed Robbery Protocol:\n\n1. Do NOT resist — hand over valuables\n2. Stay calm and observe the suspect\n3. Call Campus Security: 031 260 7456\n4. Call SAPS: 10111\n5. Note height, clothing, direction of escape\n6. Do not pursue the suspect\n\nReport the incident via the app immediately after you are safe."

            text.contains("assault") || text.contains("attack") ||
                    text.contains("violence") ->
                "⚠️ Assault/Violence Protocol:\n\n1. Move to a safe location immediately\n2. Call Campus Security: 031 260 7456\n3. Call SAPS if serious: 10111\n4. Seek medical attention if injured\n5. Do not wash or change clothes (preserve evidence)\n6. Contact Student Counselling: 031 260 2414\n\nYou are not alone. Support is available 24/7."

            text.contains("bomb") || text.contains("threat") ||
                    text.contains("explosion") ->
                "💣 Bomb Threat Protocol:\n\n1. Do NOT touch suspicious objects\n2. Evacuate the area immediately\n3. Call Campus Security: 031 260 7456\n4. Call SAPS Bomb Disposal: 10111\n5. Do not use mobile phones near the device\n6. Keep others away from the area\n\nTake all threats seriously!"

            text.contains("report") || text.contains("how to") ||
                    text.contains("submit") ->
                "📋 How to Report an Incident:\n\n1. Tap the gold Report button on the dashboard\n2. Enter a clear title for the incident\n3. Describe what happened in detail\n4. Enter the exact campus location\n5. Attach a photo if safe to do so\n6. Submit — security is notified instantly\n\nThe AI will automatically classify severity as Critical, Moderate or Low."

            text.contains("safe") || text.contains("tip") ||
                    text.contains("prevent") ->
                "🛡️ UKZN Westville Safety Tips:\n\n• Walk in groups especially at night\n• Keep valuables out of sight\n• Use well-lit pathways\n• Save emergency numbers on speed dial\n• Report suspicious activity immediately\n• Don't share your access card\n• Lock your vehicle and office\n• Be aware of your surroundings\n\nStay safe on campus!"

            text.contains("where") || text.contains("location") ||
                    text.contains("building") || text.contains("block") ->
                "📍 Key UKZN Westville Locations:\n\n• Security Office: Main Gate Entrance\n• Campus Clinic: Student Services Building\n• Student Counselling: Admin Block Level 2\n• Library: Central Campus\n• Engineering Block: East Campus\n• Residences: North Campus\n• Sports Centre: West Campus\n\nGPS: -29.8668°, 30.9801°"

            text.contains("hello") || text.contains("hi") ||
                    text.contains("hey") ->
                "👋 Hello! I'm UKZN SafetyAI.\n\nI'm here to help you stay safe on the Westville campus. You can ask me about:\n\n• Emergency procedures\n• Campus safety tips\n• How to report incidents\n• Emergency contact numbers\n• Building locations\n\nWhat do you need help with?"

            text.contains("thank") || text.contains("thanks") ->
                "You're welcome! Stay safe on campus.\n\nRemember — if you ever feel unsafe:\n• Call Security: 031 260 7456\n• Use the Report button in the app\n• Call SAPS: 10111\n\nIs there anything else I can help you with?"

            else ->
                "I'm not sure about that specific query. Here's what I can help with:\n\n• Type contacts for emergency numbers\n• Type fire for fire emergency steps\n• Type medical for medical emergency help\n• Type robbery for robbery protocol\n• Type report for how to report incidents\n• Type safety tips for prevention advice\n• Type locations for campus building info\n\nOr describe your emergency and I'll do my best to help!"
        }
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
                        Icon(
                            Icons.Filled.Psychology,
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
                            "SafetyAI Assistant",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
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
                                "Online",
                                fontSize = 10.sp,
                                color = Color(0xFF4ade80),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        },
        bottomBar = {
            Card(
                shape = RoundedCornerShape(0.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .navigationBarsPadding(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        placeholder = {
                            Text(
                                "Ask about campus safety...",
                                fontSize = 13.sp,
                                color = Color.Gray
                            )
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(24.dp),
                        maxLines = 3,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = UKZNBlue2,
                            unfocusedBorderColor = Color(0xFFDDE3F0),
                            focusedTextColor = Color(0xFF0A0A2E),
                            unfocusedTextColor = Color(0xFF0A0A2E)
                        )
                    )
                    FloatingActionButton(
                        onClick = {
                            if (inputText.isNotBlank()) {
                                val userMsg = inputText.trim()
                                inputText = ""
                                messages.add(
                                    ChatMessage(
                                        userMsg,
                                        isUser = true,
                                        timestamp = "Now"
                                    )
                                )
                                isTyping = true
                                coroutineScope.launch {
                                    delay(1000)
                                    val response = getBotResponse(userMsg)
                                    isTyping = false
                                    messages.add(
                                        ChatMessage(
                                            response,
                                            isUser = false,
                                            timestamp = "Now"
                                        )
                                    )
                                    listState.animateScrollToItem(messages.size - 1)
                                }
                            }
                        },
                        containerColor = UKZNBlue,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.size(52.dp)
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.Send,
                            contentDescription = "Send",
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        },
        containerColor = Color(0xFFF4F6FB)
    ) { padding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            items(messages) { message ->
                ChatBubble(message = message)
            }
            if (isTyping) {
                item {
                    TypingIndicator()
                }
            }
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser)
            Arrangement.End else Arrangement.Start
    ) {
        if (!message.isUser) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(UKZNBlue2, UKZNBlue)
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Filled.Psychology,
                    contentDescription = null,
                    tint = UKZNGold,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Column(
            horizontalAlignment = if (message.isUser)
                Alignment.End else Alignment.Start
        ) {
            Card(
                shape = RoundedCornerShape(
                    topStart = if (message.isUser) 18.dp else 4.dp,
                    topEnd = if (message.isUser) 4.dp else 18.dp,
                    bottomStart = 18.dp,
                    bottomEnd = 18.dp
                ),
                elevation = CardDefaults.cardElevation(
                    if (message.isUser) 0.dp else 2.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = if (message.isUser) UKZNBlue
                    else Color.White
                ),
                modifier = Modifier.widthIn(max = 300.dp)
            ) {
                Text(
                    message.text,
                    modifier = Modifier.padding(12.dp),
                    fontSize = 13.sp,
                    color = if (message.isUser) Color.White
                    else Color(0xFF0A0A2E),
                    lineHeight = 20.sp
                )
            }
        }

        if (message.isUser) {
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(
                        UKZNGold.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Filled.Person,
                    contentDescription = null,
                    tint = UKZNGold,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun TypingIndicator() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(UKZNBlue2, UKZNBlue)
                    ),
                    shape = RoundedCornerShape(10.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Filled.Psychology,
                contentDescription = null,
                tint = UKZNGold,
                modifier = Modifier.size(18.dp)
            )
        }
        Card(
            shape = RoundedCornerShape(
                topStart = 4.dp,
                topEnd = 18.dp,
                bottomStart = 18.dp,
                bottomEnd = 18.dp
            ),
            elevation = CardDefaults.cardElevation(2.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Row(
                modifier = Modifier.padding(
                    horizontal = 16.dp, vertical = 12.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val infiniteTransition = rememberInfiniteTransition(label = "typing")
                listOf(0, 150, 300).forEach { delayMs ->
                    val alpha by infiniteTransition.animateFloat(
                        initialValue = 0.3f,
                        targetValue = 1f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(600, delayMillis = delayMs),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "dot$delayMs"
                    )
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(
                                UKZNBlue.copy(alpha = alpha),
                                shape = RoundedCornerShape(999.dp)
                            )
                    )
                }
            }
        }
    }
}