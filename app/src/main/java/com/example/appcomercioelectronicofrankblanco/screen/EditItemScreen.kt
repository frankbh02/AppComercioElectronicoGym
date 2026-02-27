package com.example.appcomercioelectronicofrankblanco.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.appcomercioelectronicofrankblanco.components.ActionMenu
import com.example.appcomercioelectronicofrankblanco.viewModel.CreateItemViewModel
import com.example.appcomercioelectronicofrankblanco.viewModel.ItemsViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun EditItemScreen(
    navController: NavController,
    id: String?,
    itemsViewModel: ItemsViewModel = koinViewModel(),
    createItemViewModel: CreateItemViewModel = koinViewModel()
) {
    val items by itemsViewModel.items.collectAsState()
    val itemToEdit by createItemViewModel.item.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(id, items) {
        items.find { it.id == id }?.let {
            createItemViewModel.setItem(it)
        }
    }

    Scaffold(topBar = {
        ActionMenu(navController)
    }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(12.dp)
        ) {
            Text(
                text = "Edit Item : $id",
                style = MaterialTheme.typography.headlineMedium,
                textDecoration = TextDecoration.Underline
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Nombre", color = Color.DarkGray) },
                value = itemToEdit.name,
                onValueChange = { createItemViewModel.setName(it) }
            )
            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Descripción", color = Color.DarkGray) },
                value = itemToEdit.description,
                onValueChange = { createItemViewModel.setDescription(it) }
            )
            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Stock", color = Color.DarkGray) },
                value = itemToEdit.stock.toString(),
                onValueChange = {
                    it.toIntOrNull()?.let { stock -> createItemViewModel.setStock(stock) }
                }
            )
            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Precio", color = Color.DarkGray) },
                value = itemToEdit.price.toString(),
                onValueChange = {
                    it.toIntOrNull()?.let { price -> createItemViewModel.setPrice(price) }
                }
            )
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { navController.popBackStack() }) {
                    Text("Cancelar")
                }
                Button(onClick = { createItemViewModel.save(navController, snackbarHostState) }) {
                    Text("Guardar")
                }
            }
        }
    }
}