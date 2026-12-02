package com.example.test_assignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.test_assignment.presentation.navigation.AppNavigation
import com.example.test_assignment.ui.theme.Test_AssignmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Test_AssignmentTheme {
                AppNavigation()
            }
        }
    }
}

