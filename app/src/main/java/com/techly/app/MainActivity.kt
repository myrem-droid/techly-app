package com.techly.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.techly.app.ui.TechlyApp
import com.techly.app.ui.theme.TechlyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TechlyTheme { TechlyApp() } }
    }
}
