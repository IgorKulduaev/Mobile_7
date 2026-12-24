package com.example.jetpack2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.jetpack2.ui.theme.JetPack2Theme
import com.example.jetpack2.ui.theme.Mobile7App

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            JetPack2Theme {
                Mobile7App()
            }
        }
    }
}