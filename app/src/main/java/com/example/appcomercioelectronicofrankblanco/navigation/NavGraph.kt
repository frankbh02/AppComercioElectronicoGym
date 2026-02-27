package com.example.appcomercioelectronicofrankblanco.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appcomercioelectronicofrankblanco.screen.CreateItemScreen
import com.example.appcomercioelectronicofrankblanco.screen.EditItemScreen
import com.example.appcomercioelectronicofrankblanco.screen.LoginScreen
import com.example.appcomercioelectronicofrankblanco.screen.RegisterScreen
import com.example.appcomercioelectronicofrankblanco.screen.ItemScreen

@Composable
fun NavGraph(startDestination: String = Screen.Login.route) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }
        composable(Screen.Items.route) {
            ItemScreen(navController)
        }

        composable(Screen.Create.route) {
            CreateItemScreen(navController)
        }
        composable(Screen.Edit.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            EditItemScreen(navController, id)
        }
    }
}

