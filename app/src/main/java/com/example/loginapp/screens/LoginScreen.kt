package com.example.loginapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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

@Composable
fun LoginScreen(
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
            Box (
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(topStart = 25.dp, bottomStart = 25.dp, bottomEnd = 25.dp))
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ){
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "icono",
                    modifier = Modifier
                        .size(60.dp)
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(2f)
                .clip(RoundedCornerShape(topStart = 70.dp))
                .background(Color(0xFFfdfdfd)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
            ){
            Text(
                text = "Login",
                fontSize = 40.sp,
                modifier = Modifier
                    .padding(top = 40.dp)
            )

            DefaultTextField("Email")
            DefaultTextField("Password", PasswordVisualTransformation())

            DefaultButton("Sing Up")

            Text("Don't have any account? Sing Up",
                    modifier = Modifier
                        .padding(top = 50.dp)
                        .clickable{
                            navController.navigate(RegisterScreenRoute)
                        }
                )
        }
    }
}


@Preview(
    showSystemUi = true
)
@Composable
fun LoginScreenView(){
    LoginAppTheme {
        LoginScreen(
            navController = rememberNavController(),
            innerPadding = PaddingValues(0.dp)
        )
    }
}
