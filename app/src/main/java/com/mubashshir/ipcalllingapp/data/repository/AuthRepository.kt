import com.mubashshir.ipcalllingapp.data.api.ApiService
import com.mubashshir.ipcalllingapp.data.model.*
import com.mubashshir.ipcalllingapp.data.local.PreferencesManager
import com.mubashshir.ipcalllingapp.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val apiService: ApiService,
    private val preferencesManager: PreferencesManager
) {

    suspend fun registerUser(request: RegisterRequest): Flow<Resource<AuthResponse>> = flow {
        emit(Resource.Loading())
        try {
            val response = apiService.registerUser(request)
            if (response.isSuccessful) {
                response.body()?.let { authResponse ->
                    authResponse.data?.let { user ->
                        preferencesManager.saveUserEmail(user.email)
                    }
                    emit(Resource.Success(authResponse))
                } ?: emit(Resource.Error("Empty response"))
            } else {
                emit(Resource.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Registration failed"))
        }
    }

    suspend fun loginUser(request: LoginRequest): Flow<Resource<AuthResponse>> = flow {
        emit(Resource.Loading())
        try {
            val response = apiService.loginUser(request)
            if (response.isSuccessful) {
                response.body()?.let { authResponse ->
                    authResponse.token?.let { token ->
                        preferencesManager.saveAuthToken(token)
                    }
                    authResponse.data?.let { user ->
                        preferencesManager.saveUserData(user)
                    }
                    emit(Resource.Success(authResponse))
                } ?: emit(Resource.Error("Empty response"))
            } else {
                emit(Resource.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Login failed"))
        }
    }

    suspend fun verifyOtp(email: String, otp: String): Flow<Resource<AuthResponse>> = flow {
        emit(Resource.Loading())
        try {
            val response = apiService.verifyProfileOtp(VerifyOtpRequest(email, otp))
            if (response.isSuccessful) {
                response.body()?.let { authResponse ->
                    emit(Resource.Success(authResponse))
                } ?: emit(Resource.Error("Empty response"))
            } else {
                emit(Resource.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Verification failed"))
        }
    }

    suspend fun forgotPassword(email: String): Flow<Resource<AuthResponse>> = flow {
        emit(Resource.Loading())
        try {
            val response = apiService.forgotPassword(ForgotPasswordRequest(email))
            if (response.isSuccessful) {
                response.body()?.let { authResponse ->
                    emit(Resource.Success(authResponse))
                } ?: emit(Resource.Error("Empty response"))
            } else {
                emit(Resource.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Failed to send reset email"))
        }
    }

    suspend fun changePassword(
        oldPassword: String,
        newPassword: String,
        confirmPassword: String
    ): Flow<Resource<AuthResponse>> = flow {
        emit(Resource.Loading())
        try {
            val token = preferencesManager.getAuthToken()
            if (token == null) {
                emit(Resource.Error("No auth token found"))
                return@flow
            }

            val response = apiService.changePassword(
                token,
                ChangePasswordRequest(oldPassword, newPassword, confirmPassword)
            )
            if (response.isSuccessful) {
                response.body()?.let { authResponse ->
                    emit(Resource.Success(authResponse))
                } ?: emit(Resource.Error("Empty response"))
            } else {
                emit(Resource.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Failed to change password"))
        }
    }

    suspend fun logout() {
        preferencesManager.clearSession()
    }
}
