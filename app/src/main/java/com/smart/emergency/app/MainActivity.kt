package com.smart.emergency.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.smart.emergency.app.data.NotificationHelper
import com.smart.emergency.app.ui.theme.IncidentListScreen
import com.smart.emergency.app.ui.theme.LoginScreen
import com.smart.emergency.app.ui.theme.ReportScreen
import com.smart.emergency.app.ui.theme.SignUpScreen
import com.smart.emergency.app.ui.theme.SmartEmergencyAppTheme
import com.smart.emergency.app.viewmodel.IncidentViewModel

class MainActivity : ComponentActivity() {

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        NotificationHelper.createNotificationChannel(this)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }

        enableEdgeToEdge()
        setContent {
            var isDarkMode by remember { mutableStateOf(false) }

            SmartEmergencyAppTheme(darkTheme = isDarkMode) {
                val viewModel: IncidentViewModel = viewModel()
                var isLoggedIn by remember { mutableStateOf(false) }
                var showReport by remember { mutableStateOf(false) }
                var showSignUp by remember { mutableStateOf(false) }

                when {
                    showSignUp -> {
                        SignUpScreen(
                            onSignUpSuccess = {
                                showSignUp = false
                            },
                            onBack = { showSignUp = false }
                        )
                    }
                    !isLoggedIn -> {
                        LoginScreen(
                            onLoginSuccess = { isLoggedIn = true },
                            onSignUp = { showSignUp = true }
                        )
                    }
                    showReport -> {
                        ReportScreen(
                            viewModel = viewModel,
                            onBack = { showReport = false }
                        )
                    }
                    else -> {
                        IncidentListScreen(
                            viewModel = viewModel,
                            onAddClick = { showReport = true },
                            onLogout = { isLoggedIn = false },
                            isDarkMode = isDarkMode,
                            onToggleDarkMode = { isDarkMode = !isDarkMode }
                        )
                    }
                }
            }
        }
    }
}