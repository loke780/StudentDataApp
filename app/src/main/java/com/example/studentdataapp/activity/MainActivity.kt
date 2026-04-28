package com.example.studentdataapp.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.studentdataapp.screens.AppScreen
import com.example.studentdataapp.ui.theme.StudentDataAppTheme


class  MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()
            setContent {
                StudentDataAppTheme {
                    AppScreen()
                }
            }
        }
    }

@Composable
@Preview(showBackground = true, name = "preview")
fun Preview() {
    AppScreen()
}

