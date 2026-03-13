package com.example.ui_login_register

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.ui_login_register.View.LoginPage
import com.example.ui_login_register.ui.theme.Ui_Login_RegisterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Ui_Login_RegisterTheme {
                // A surface container using the 'background' color from the theme
                val navController = rememberNavController()


                LoginPage(navController = navController)
            }
        }
    }
}



