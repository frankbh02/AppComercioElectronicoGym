package com.example.appcomercioelectronicofrankblanco.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.appcomercioelectronicofrankblanco.navigation.Screen
import com.example.appcomercioelectronicofrankblanco.R
import com.example.appcomercioelectronicofrankblanco.viewModel.LoginScreenViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen( navController: NavController, loginScreenViewModel: LoginScreenViewModel = viewModel()) {
    val email by loginScreenViewModel.email.collectAsState()
    val password by loginScreenViewModel.password.collectAsState()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Proveo") },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Menu, contentDescription = "Menú")
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.AccountBox, contentDescription = "Cuenta")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(vertical = 40.dp, horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.logoproveo),
                contentDescription = "Logo de Proveo",
                modifier = Modifier.size(200.dp)
            )

            Spacer(modifier = Modifier.height(50.dp))

            Text(
                text = "Iniciar Sesión",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(18.dp))

            TextField(
                value = email,
                onValueChange = { loginScreenViewModel.setEmail(it) },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            TextField(
                value = password,
                onValueChange = { loginScreenViewModel.setPassword(it) },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(50.dp))

            Button(
                onClick = {navController.navigate(Screen.Items.route) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                )
            ) {
                Text("Iniciar Sesión")
            }

            TextButton(
                onClick = {navController.navigate(Screen.Register.route)})
             {
                Text("¿No tienes cuenta? Regístrate")
            }
        }
    }
}
