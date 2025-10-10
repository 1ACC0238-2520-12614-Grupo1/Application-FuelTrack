package com.example.fueltrackprot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.fueltrackprot.navigation.AppNav
import com.example.fueltrackprot.ui.theme.FuelTrackTheme
import com.example.fueltrackprot.di.FakeRepos   // ← import

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inicializa persistencia (SharedPreferences) y seed de datos
        FakeRepos.init(applicationContext)       // ← **importante**

        enableEdgeToEdge()
        setContent {
            FuelTrackTheme {
                AppNav()
            }
        }
    }
}
