package com.example.appcomercioelectronicofrankblanco.domain.model

import com.google.firebase.firestore.DocumentId

data class Item(
    @DocumentId val id: String = "",
    val name: String,
    val description: String,
    val price: Int,
    val stock: Int
)  {
    constructor() : this(name = "", description = "", price = 0, stock = 0)
}