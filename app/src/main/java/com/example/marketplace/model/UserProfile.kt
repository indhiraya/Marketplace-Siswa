package com.example.marketplace.model

data class UserProfile(
    val name: String = "John Siswa",
    val studentClass: String = "XII RPL 1",
    val email: String = "john.siswa@sekolah.id",
    val photoUri: String? = null
)