package com.example.everysinglecatapp.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class CatDetailsDto(
    val id: String = "",
    val name: String = "",
    @SerialName("life_span") val life_span: String = "",
    val temperament: String = "",
    val origin: String = "",
    val description: String = "",
    @SerialName("breed_group") val breedGroup: String = "",
    val history: String = "",
    val weight: MetricValue = MetricValue(),
    val height: MetricValue = MetricValue(),
    val image: BreedPhoto = BreedPhoto()
)

@Serializable
data class MetricValue(
    val metric: String = ""
)

@Serializable
data class BreedPhoto(
    val url: String = ""
)