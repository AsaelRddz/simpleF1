package com.arddz.simplef1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.arddz.simplef1.presentation.features.home.HomeScreen
import com.arddz.simplef1.presentation.theme.SimpleF1Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleF1Theme {
                HomeScreen()
            }
        }
    }
}
