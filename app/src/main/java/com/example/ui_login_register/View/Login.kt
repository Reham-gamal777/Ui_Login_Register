package com.example.ui_login_register.View

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ui_login_register.R

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginPage(navController: NavController) {

    val context = LocalContext.current

    val snackbarHostState = remember { SnackbarHostState() }

    val emailVal = remember { mutableStateOf("") }
    val passwordVal = remember { mutableStateOf("") }
    val passwordVisibility = remember { mutableStateOf(false) }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                modifier = Modifier
                    .width(300.dp)
                    .height(250.dp)
                    .padding(bottom = 20.dp),
                painter = painterResource(R.drawable.images_login),
                contentDescription = "Login Image",
                contentScale = ContentScale.Fit
            )

            Text(
                text = "Sign In",
                style = TextStyle(
                    fontSize = 30.sp,
                    fontFamily = FontFamily.Serif,
                    color = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = emailVal.value,
                onValueChange = { emailVal.value = it },
                label = {
                    Text(
                        text = "Email",
                        style = TextStyle(fontSize = 18.sp)
                    )
                },
                placeholder = { Text("Enter your Email") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(0.8f),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    unfocusedBorderColor = Color.Black,
                    focusedBorderColor = Color.Black,
                    textColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedTextField(
                value = passwordVal.value,
                onValueChange = { passwordVal.value = it },
                label = {
                    Text(
                        text = "Password",
                        style = TextStyle(fontSize = 18.sp)
                    )
                },
                placeholder = { Text("Enter your Password") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(0.8f),
                visualTransformation =
                if (passwordVisibility.value) VisualTransformation.None
                else PasswordVisualTransformation(),

                trailingIcon = {
                    IconButton(
                        onClick = {
                            passwordVisibility.value = !passwordVisibility.value
                        }
                    ) {
                        Icon(
                            painter = painterResource(
                                id = R.drawable.baseline_remove_red_eye_24
                            ),
                            contentDescription = "Password",
                            tint = if (passwordVisibility.value)
                                Color.Blue
                            else
                                Color.Gray
                        )
                    }
                },

                colors = TextFieldDefaults.outlinedTextFieldColors(
                    unfocusedBorderColor = Color.Black,
                    focusedBorderColor = Color.Black,
                    textColor = Color.Black
                )

            )
            Spacer(modifier = Modifier.padding(20.dp))
            Button(
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                onClick = {
                    when {
                        emailVal.value.isEmpty() -> {
                            Toast.makeText(context, "Please enter your email", Toast.LENGTH_LONG)
                                .show()
                        }

                        passwordVal.value.isEmpty() -> {
                            Toast.makeText(context, "Please enter your password", Toast.LENGTH_LONG)
                                .show()
                        }

                        else -> {
                            Toast.makeText(context, "Logged Succesfull", Toast.LENGTH_LONG).show()
                        }
                    }

                }, modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(50.dp)
            ) {
                Text(text = "Sigin In", style = TextStyle(fontSize = 20.sp, color = Color.Black))

            }
            Spacer(modifier = Modifier.padding(20.dp))
            Text(
                text = "Creat an Account?",
                color = Color.Black,
                modifier = Modifier.clickable { navController.navigate("register_page") })
            Spacer(modifier = Modifier.padding(20.dp))
        }
    }
}

