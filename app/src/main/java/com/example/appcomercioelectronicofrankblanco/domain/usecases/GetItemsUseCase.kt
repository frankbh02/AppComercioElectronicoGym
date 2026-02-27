package com.example.appcomercioelectronicofrankblanco.domain.usecases

import com.example.appcomercioelectronicofrankblanco.data.repository.ItemFireStoreRepository
import com.example.appcomercioelectronicofrankblanco.domain.model.Item
import kotlinx.coroutines.flow.Flow

class GetItemsUseCase (private val itemFireStoreRepository: ItemFireStoreRepository) {
    operator fun invoke(): Flow<List<Item>> {
        return itemFireStoreRepository.list()
    }
}