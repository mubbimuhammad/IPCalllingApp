package com.mubashshir.ipcalllingapp.presentation.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mubashshir.ipcalllingapp.presentation.screens.auth.ChangePasswordScreen
import com.mubashshir.ipcalllingapp.presentation.screens.auth.ForgotPasswordScreen
import com.mubashshir.ipcalllingapp.presentation.screens.auth.LoginScreen
import com.mubashshir.ipcalllingapp.presentation.screens.auth.SignupScreen
import com.mubashshir.ipcalllingapp.presentation.screens.auth.VerificationScreen
import com.mubashshir.ipcalllingapp.presentation.screens.calling.CallingScreen
import com.mubashshir.ipcalllingapp.presentation.screens.main.CallsScreen
import com.mubashshir.ipcalllingapp.presentation.screens.main.DialerScreen
import com.mubashshir.ipcalllingapp.presentation.screens.profile.ProfileScreen
import com.mubashshir.ipcalllingapp.presentation.screens.settings.ChangeEmailScreen
import com.mubashshir.ipcalllingapp.presentation.screens.settings.ChangeNameScreen
import com.mubashshir.ipcalllingapp.presentation.screens.settings.NotificationsScreen
import com.mubashshir.ipcalllingapp.presentation.screens.settings.PrivacyScreen
import com.mubashshir.ipcalllingapp.presentation.screens.settings.SettingsScreen

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: String = "login"
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Auth Screens
        composable("login") {
            LoginScreen(navController)
        }
        composable("signup") {
            SignupScreen(navController)
        }
        composable("forgot_password") {
            ForgotPasswordScreen(navController)
        }
        composable("verify_otp/{email}") { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            VerificationScreen(navController, email)
        }
        composable("change_password") {
            ChangePasswordScreen(navController)
        }

        // Main Screens
        composable("main") {
            CallsScreen(navController)
        }
        composable("profile") {
            ProfileScreen(navController)
        }
        composable("calling/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            CallingScreen(userId, navController)
        }
        composable("dialer") {
            DialerScreen(navController)
        }

        // Settings Screens
        composable("settings") {
            SettingsScreen(navController)
        }
        composable("notifications") {
            NotificationsScreen(navController)
        }
        composable("privacy") {
            PrivacyScreen(navController)
        }
        composable("change_name") {
            ChangeNameScreen(navController)
        }
        composable("change_email") {
            ChangeEmailScreen(navController)
        }
    }
}