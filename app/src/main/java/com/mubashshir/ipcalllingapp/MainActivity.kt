package com.mubashshir.ipcalllingapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.navigation.compose.rememberNavController
import com.mubashshir.ipcalllingapp.data.local.PreferencesManager
import com.mubashshir.ipcalllingapp.presentation.navigation.NavGraph
import com.mubashshir.ipcalllingapp.ui.theme.IpCallingTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var preferencesManager: PreferencesManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val startDestination = runBlocking {
            if (preferencesManager.isLoggedIn().first()) "main" else "login"
        }

        setContent {
            IpCallingTheme {
                val navController = rememberNavController()
                NavGraph(
                    navController = navController,
                    startDestination = startDestination
                )
            }
        }
    }
}