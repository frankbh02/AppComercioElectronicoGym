package com.example.appcomercioelectronicofrankblanco.navigation

sealed class Screen(val route: String) {

    data object Login : Screen("Login")

    data object Register : Screen("Register")

    data object Items : Screen("Item")

    data object Create : Screen("Create")

    data object Edit : Screen("edit/{id}") {
        fun createRoute(id: String) = "edit/$id"
    }
}