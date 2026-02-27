package com.example.appcomercioelectronicofrankblanco.di

import com.example.appcomercioelectronicofrankblanco.data.repository.ItemFireStoreRepository
import com.example.appcomercioelectronicofrankblanco.domain.usecases.DeleteItemUseCase
import com.example.appcomercioelectronicofrankblanco.domain.usecases.GetItemsUseCase
import com.example.appcomercioelectronicofrankblanco.domain.usecases.SaveItemUseCase
import com.example.appcomercioelectronicofrankblanco.viewModel.CreateItemViewModel
import com.example.appcomercioelectronicofrankblanco.viewModel.ItemsViewModel
import com.google.firebase.firestore.FirebaseFirestore
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single { FirebaseFirestore.getInstance() }

    single { ItemFireStoreRepository(get()) }

    factory { GetItemsUseCase(get()) }

    factory { DeleteItemUseCase(get()) }

    factory { SaveItemUseCase(get()) }

    viewModel { ItemsViewModel(get(), get()) }

    viewModel { CreateItemViewModel(get()) }
}