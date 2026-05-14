package com.example.cafeteraejercicio1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.cafeteraejercicio1.ui.screens.CafeteraScreen
import com.example.cafeteraejercicio1.ui.theme.Cafeteraejercicio1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cafeteraejercicio1Theme {
                CafeteraScreen()
            }
        }
    }
}