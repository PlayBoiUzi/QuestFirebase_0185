package com.example.praktikum10.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataSiswa(
    @SerialName("Id")
    val id: Int,
    val nama: String,
    val alamat: String,
    val telpon: String
)