package com.example.everysinglecatapp.domain.model

data class Cat(
    val id: Int?,
    val idApi: String,
    val name: String,
    val temperament: String?,
    val origin: String?,
    val description: String?,
    val lifeSpan: String?,
    val imageUrl: String?
)
