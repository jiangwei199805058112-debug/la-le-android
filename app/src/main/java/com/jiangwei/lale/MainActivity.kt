package com.jiangwei.lale

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.jiangwei.lale.ui.app.LaLeApp
import com.jiangwei.lale.ui.theme.LaLeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LaLeTheme {
                LaLeApp()
            }
        }
    }
}
