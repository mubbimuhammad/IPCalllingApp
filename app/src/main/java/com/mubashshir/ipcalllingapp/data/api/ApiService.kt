package com.mubashshir.ipcalllingapp.data.api

import com.mubashshir.ipcalllingapp.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @POST("users/auth/register")
    suspend fun registerUser(@Body request: RegisterRequest): Response<AuthResponse>

    @POST("users/auth/login")
    suspend fun loginUser(@Body request: LoginRequest): Response<AuthResponse>

    @POST("users/auth/verify-profile-otp")
    suspend fun verifyProfileOtp(@Body request: VerifyOtpRequest): Response<AuthResponse>

    @POST("users/auth/resend-profile-otp")
    suspend fun resendProfileOtp(@Body request: ResendOtpRequest): Response<AuthResponse>

    @POST("users/auth/forgot-password")
    suspend fun forgotPassword(@Body request: ForgotPasswordRequest): Response<AuthResponse>

    @POST("users/auth/verify-password-otp")
    suspend fun verifyPasswordOtp(@Body request: VerifyOtpRequest): Response<AuthResponse>

    @POST("users/auth/set-password")
    suspend fun setPassword(@Body request: ChangePasswordRequest): Response<AuthResponse>

    @POST("users/auth/change-password")
    suspend fun changePassword(
        @Header("Authorization") token: String,
        @Body request: ChangePasswordRequest
    ): Response<AuthResponse>
}