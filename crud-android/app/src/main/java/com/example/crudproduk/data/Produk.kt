package com.example.crudproduk.data

data class Produk(
    val id: String?,
    val nama_produk: String,
    val harga: String,
    val foto_produk: String?,
    val foto_url: String? = null
)
