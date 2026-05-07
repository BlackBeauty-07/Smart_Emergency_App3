package com.smart.emergency.app.ui.theme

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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smart.emergency.app.data.UserRepository

@Composable
fun SignUpScreen(
    onSignUpSuccess: () -> Unit,
    onBack: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current  // ← ADD THIS HERE at top
    var fullName by remember { mutableStateOf("") }
    var studentNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    var successMessage by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF020818),
                        Color(0xFF03112E),
                        Color(0xFF003B8E).copy(alpha = 0.8f)
                    )
                )
            )
    ) {
        // Background glow top left
        Box(
            modifier = Modifier
                .size(400.dp)
                .offset(x = (-100).dp, y = (-100).dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            UKZNBlue.copy(alpha = 0.3f),
                            Color.Transparent
                        )
                    ),
                    shape = RoundedCornerShape(50)
                )
        )

        // Background glow bottom right
        Box(
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 80.dp, y = 80.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            UKZNGold.copy(alpha = 0.2f),
                            Color.Transparent
                        )
                    ),
                    shape = RoundedCornerShape(50)
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // Back button row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = UKZNGold
                    )
                }
                Text(
                    "Back to Login",
                    fontSize = 13.sp,
                    color = UKZNGold,
                    fontWeight = FontWeight.Medium
                )
            }

            // Logo
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(UKZNBlue2, UKZNBlue)
                        ),
                        shape = RoundedCornerShape(22.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🎓", fontSize = 28.sp)
                    Text(
                        "UKZN",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Black,
                        color = UKZNGold,
                        letterSpacing = 1.sp
                    )
                }
            }

            Text(
                "UKZN WESTVILLE",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = UKZNGold,
                letterSpacing = 3.sp
            )
            Text(
                "Create Account",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                "Register for campus emergency access",
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.4f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Sign up card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.06f)
                ),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Full name
                    SignUpField(
                        value = fullName,
                        onValueChange = { fullName = it },
                        label = "Full Name",
                        placeholder = "e.g. John Dlamini"
                    )

                    // Student number
                    SignUpField(
                        value = studentNumber,
                        onValueChange = { studentNumber = it },
                        label = "Student/Staff Number",
                        placeholder = "e.g. 223078078"
                    )

                    // Email
                    SignUpField(
                        value = email,
                        onValueChange = { email = it },
                        label = "UKZN Email",
                        placeholder = "e.g. 223078078@stu.ukzn.ac.za"
                    )

                    // Password
                    SignUpField(
                        value = password,
                        onValueChange = { password = it },
                        label = "Password",
                        placeholder = "Create a strong password",
                        isPassword = true
                    )

                    // Confirm password
                    SignUpField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        label = "Confirm Password",
                        placeholder = "Re-enter your password",
                        isPassword = true
                    )

                    // Error message
                    AnimatedVisibility(visible = errorMessage.isNotEmpty()) {
                        Surface(
                            color = CriticalRed.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "⚠️ $errorMessage",
                                color = CriticalRed,
                                fontSize = 13.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }

                    // Success message
                    AnimatedVisibility(visible = successMessage.isNotEmpty()) {
                        Surface(
                            color = SafeGreen.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "✅ $successMessage",
                                color = SafeGreen,
                                fontSize = 13.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }

                    // Sign up button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(UKZNBlue2, UKZNBlue)
                                ),
                                shape = RoundedCornerShape(14.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Button(
                            onClick = {
                                when {
                                    fullName.isBlank() -> {
                                        errorMessage = "Please enter your full name"
                                    }
                                    studentNumber.isBlank() -> {
                                        errorMessage = "Please enter your student number"
                                    }
                                    email.isBlank() -> {
                                        errorMessage = "Please enter your email"
                                    }
                                    !email.contains("@") -> {
                                        errorMessage = "Please enter a valid email"
                                    }
                                    password.isBlank() -> {
                                        errorMessage = "Please enter a password"
                                    }
                                    password.length < 4 -> {
                                        errorMessage = "Password must be at least 4 characters"
                                    }
                                    password != confirmPassword -> {
                                        errorMessage = "Passwords do not match"
                                    }

                                    else -> {
                                        if (UserRepository.isStudentNumberTaken(context, studentNumber)) {
                                            errorMessage = "This student number is already registered"
                                        } else {
                                            UserRepository.registerUser(context, fullName, studentNumber, email, password)
                                            errorMessage = ""
                                            successMessage = "Account created successfully!"
                                            onSignUpSuccess()
                                        }
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxSize(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Transparent
                            ),
                            shape = RoundedCornerShape(14.dp),
                            elevation = ButtonDefaults.buttonElevation(0.dp)
                        ) {
                            Text(
                                "Create Account  →",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                letterSpacing = 1.sp
                            )
                        }
                    }

                    // Footer
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            "🔒 Secured by UKZN Campus Safety",
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.3f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun SignUpField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    isPassword: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(
                label,
                color = Color.White.copy(alpha = 0.6f)
            )
        },
        placeholder = {
            Text(
                placeholder,
                color = Color.White.copy(alpha = 0.3f),
                fontSize = 13.sp
            )
        },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        visualTransformation = if (isPassword)
            PasswordVisualTransformation()
        else
            androidx.compose.ui.text.input.VisualTransformation.None,
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = UKZNGold,
            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = UKZNGold
        )
    )
}