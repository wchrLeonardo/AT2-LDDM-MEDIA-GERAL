package com.example.at2_media_geral

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.at2_media_geral.ui.AlunoScreen
import com.example.at2_media_geral.ui.theme.AT2_MEDIAGERALTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AT2_MEDIAGERALTheme {
                AlunoScreen()
            }
        }
    }
}