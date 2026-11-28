package com.gvkgroup.tunda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.gvkgroup.tunda.routes.TundaApp
import com.gvkgroup.tunda.ui.theme.TundaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TundaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TundaApp(modifier=Modifier.padding(innerPadding))
                }
            }
        }
    }
}
