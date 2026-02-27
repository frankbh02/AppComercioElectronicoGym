package com.example.appcomercioelectronicofrankblanco.domain.usecases
import com.example.appcomercioelectronicofrankblanco.data.repository.ItemFireStoreRepository

class DeleteItemUseCase (private val itemFireStoreRepository: ItemFireStoreRepository) {
    suspend operator fun invoke(id: String): Boolean {
        return itemFireStoreRepository.delete(id)
    }
}