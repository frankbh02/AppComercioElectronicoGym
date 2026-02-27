package com.example.appcomercioelectronicofrankblanco.domain.usecases

import com.example.appcomercioelectronicofrankblanco.data.repository.ItemFireStoreRepository
import com.example.appcomercioelectronicofrankblanco.domain.model.Item

class SaveItemUseCase (private val itemFireStoreRepository: ItemFireStoreRepository) {
    suspend operator fun invoke(item: Item): Boolean {
        return itemFireStoreRepository.save(item)
    }
}