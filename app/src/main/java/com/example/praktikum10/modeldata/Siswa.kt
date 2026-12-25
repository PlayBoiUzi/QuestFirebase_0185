package com.example.praktikum10.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class Siswa(
    val id: Long = 0L,
    val nama: String = "",
    val alamat: String = "",
    val telpon: String = ""
)