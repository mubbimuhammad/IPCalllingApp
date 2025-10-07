package com.mubashshir.ipcalllingapp.presentation.screens.auth


import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun VerificationScreen(
    navController: NavController,
    email: String
) {
    var otp1 by remember { mutableStateOf("") }
    var otp2 by remember { mutableStateOf("") }
    var otp3 by remember { mutableStateOf("") }
    var otp4 by remember { mutableStateOf("") }
    var resendEnabled by remember { mutableStateOf(false) }

    val focusRequester2 = remember { FocusRequester() }
    val focusRequester3 = remember { FocusRequester() }
    val focusRequester4 = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current

    LaunchedEffect(Unit) {
        delay(30000) // 30 seconds
        resendEnabled = true
    }

    Scaffold(
        containerColor = Color.White
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF2196F3)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "IP",
                            color = Color.White,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = "Verification",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = "Hi, Welcome Back",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Enter Your Email",
                    fontSize = 16.sp,
                    color = Color.Black
                )

                // OTP Input Boxes
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    OtpTextField(
                        value = otp1,
                        onValueChange = {
                            if (it.length <= 1) {
                                otp1 = it
                                if (it.isNotEmpty()) {
                                    focusRequester2.requestFocus()
                                }
                            }
                        }
                    )
                    OtpTextField(
                        value = otp2,
                        onValueChange = {
                            if (it.length <= 1) {
                                otp2 = it
                                if (it.isNotEmpty()) {
                                    focusRequester3.requestFocus()
                                }
                            }
                        },
                        modifier = Modifier.focusRequester(focusRequester2)
                    )
                    OtpTextField(
                        value = otp3,
                        onValueChange = {
                            if (it.length <= 1) {
                                otp3 = it
                                if (it.isNotEmpty()) {
                                    focusRequester4.requestFocus()
                                }
                            }
                        },
                        modifier = Modifier.focusRequester(focusRequester3)
                    )
                    OtpTextField(
                        value = otp4,
                        onValueChange = {
                            if (it.length <= 1) {
                                otp4 = it
                                if (it.isNotEmpty()) {
                                    focusManager.clearFocus()
                                }
                            }
                        },
                        modifier = Modifier.focusRequester(focusRequester4)
                    )
                }

                Button(
                    onClick = {
                        navController.navigate("main") {
                            popUpTo("login") { inclusive = true }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2196F3)
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Continue",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Text(
                    text = if (resendEnabled) {
                        "Resend code"
                    } else {
                        "If you didn't receive a code Resend"
                    },
                    color = if (resendEnabled) Color(0xFF2196F3) else Color.Gray,
                    modifier = Modifier.clickable(enabled = resendEnabled) {
                        // Handle resend
                        resendEnabled = false
                    }
                )
            }
        }
    }
}

@Composable
fun OtpTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.size(60.dp),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        textStyle = LocalTextStyle.current.copy(
            textAlign = TextAlign.Center,
            fontSize = 20.sp
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF2196F3),
            unfocusedBorderColor = Color.LightGray
        )
    )
}