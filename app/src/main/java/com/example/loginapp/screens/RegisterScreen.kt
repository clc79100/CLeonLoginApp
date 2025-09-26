package com.example.loginapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldDecorator
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.loginapp.components.DefaultButton
import com.example.loginapp.components.DefaultTextField
import com.example.loginapp.ui.theme.LoginAppTheme
import kotlin.random.Random

@Composable
fun RegisterScreen(
    navController: NavController,
    innerPadding : PaddingValues
){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)

    ) {
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            Text("Sing Up",
                fontSize = 40.sp,
                color = Color.White)
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(5f)
                .clip(RoundedCornerShape(topStart = 70.dp))
                .background(Color(0xFFfdfdfd)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ){
            DefaultTextField("First name")
            DefaultTextField("Last name")
            DefaultTextField("Email")
            DefaultTextField("Password", PasswordVisualTransformation())
            DefaultTextField("Confirm password", PasswordVisualTransformation())

            DefaultButton("Sing Up")

            Text("Already have any account? Sing In",
                modifier = Modifier
                    .padding(top = 50.dp)
            )
        }
    }
}

@Preview(
    showSystemUi = true
)
@Composable
fun RigisterScreenView(){
    LoginAppTheme {
        RegisterScreen(
            navController = rememberNavController(),
            innerPadding = PaddingValues(0.dp)
        )
    }
}