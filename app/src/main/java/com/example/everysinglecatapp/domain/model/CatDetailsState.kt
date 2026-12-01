package com.example.everysinglecatapp.domain.model

data class CatDetailsState(
    val isLoading: Boolean = false,
    val catDetails: CatDetails? = null,
    val error: String? = null
)
