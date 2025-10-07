package com.mubashshir.ipcalllingapp.di


import AuthRepository
import android.content.Context
import com.google.gson.Gson
import com.mubashshir.ipcalllingapp.data.api.ApiService
import com.mubashshir.ipcalllingapp.data.api.RetrofitClient
import com.mubashshir.ipcalllingapp.data.local.PreferencesManager
import com.mubashshir.ipcalllingapp.data.repository.CallRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApiService(): ApiService = RetrofitClient.instance

    @Provides
    @Singleton
    fun provideGson(): Gson = Gson()

    @Provides
    @Singleton
    fun providePreferencesManager(
        @ApplicationContext context: Context,
        gson: Gson
    ): PreferencesManager = PreferencesManager(context, gson)

    @Provides
    @Singleton
    fun provideAuthRepository(
        apiService: ApiService,
        preferencesManager: PreferencesManager
    ): AuthRepository = AuthRepository(apiService, preferencesManager)

    @Provides
    @Singleton
    fun provideCallRepository(): CallRepository = CallRepository()
}
