package com.mubashshir.ipcalllingapp.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val id: String,
    val fullName: String,
    val userName: String,
    val email: String,
    val phone: String,
    val role: String,
    val profilePicture: String? = null,
    val status: String? = "pending",
    val otpVerify: Boolean = false,
    val createdAt: String? = null,
    val updatedAt: String? = null,
    val isOnline: Boolean = false,
    val lastSeen: String? = null
) : Parcelable

@Parcelize
data class CallUser(
    val id: String,
    val name: String,
    val phone: String,
    val profilePicture: String? = null,
    val lastCallTime: String,
    val callType: CallType = CallType.INCOMING,
    val isOnline: Boolean = false
) : Parcelable

enum class CallType {
    INCOMING, OUTGOING, MISSED, VIDEO
}

data class AuthResponse(
    val success: Boolean,
    val message: String,
    val data: User? = null,
    val token: String? = null
)

data class RegisterRequest(
    val fullName: String,
    val userName: String,
    val email: String,
    val phone: String,
    val password: String,
    val confirmPassword: String
)

data class LoginRequest(
    val loginId: String,
    val password: String
)

data class VerifyOtpRequest(
    val email: String,
    val otp: String
)

data class ResendOtpRequest(
    val email: String
)

data class ForgotPasswordRequest(
    val email: String
)

data class ChangePasswordRequest(
    val oldPassword: String,
    val password: String,
    val confirmPassword: String
)