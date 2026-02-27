package com.example.appcomercioelectronicofrankblanco.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBox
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
import com.example.appcomercioelectronicofrankblanco.viewModel.RegisterScreenViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(navController: NavController, registerScreenViewModel: RegisterScreenViewModel = viewModel()
) {
    val email by registerScreenViewModel.email.collectAsState()
    val password by registerScreenViewModel.password.collectAsState()
    val confirmpassword by registerScreenViewModel.confirmarpassword.collectAsState()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registro de Usuario") },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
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
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.logoproveo),
                contentDescription = "Logo de Proveo",
                modifier = Modifier.size(200.dp)
            )

            Spacer(modifier = Modifier.height(50.dp))

            Text(
                text = "Crear Cuenta",
                style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(14.dp))

            TextField(
                value = email,
                onValueChange = { registerScreenViewModel.setEmail(it) },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            TextField(
                value = password,
                onValueChange = { registerScreenViewModel.setPassword(it) },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            TextField(
                value = confirmpassword,
                onValueChange = { registerScreenViewModel.setConfirmarPassword(it) },
                label = { Text("Confirmar Contraseña") },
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
                Text("Registrarse")
            }

            TextButton(onClick ={navController.navigate(Screen.Login.route)}) {
                Text("¿Ya tienes cuenta? Inicia sesión")
            }
        }
    }
}
