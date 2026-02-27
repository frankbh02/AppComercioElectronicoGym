package com.example.appcomercioelectronicofrankblanco

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.appcomercioelectronicofrankblanco.navigation.NavGraph
import com.example.appcomercioelectronicofrankblanco.ui.theme.AppComercioElectronicoFrankBlancoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppComercioElectronicoFrankBlancoTheme {
                NavGraph()
            }
        }
    }
}