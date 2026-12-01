package com.example.everysinglecatapp.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CatDto(
    val id: String,
    val name: String,
    val temperament: String?,
    val origin: String?,
    val description: String?,
    @SerialName("life_span")
    val life_span: String?,
    val image: CatImage?
)
@Serializable
data class CatImage(
    val id: String,
    val url: String,
    val width: Int,
    val height: Int
)
