package com.example.everysinglecatapp.navigation

import kotlinx.serialization.Serializable


@Serializable
data object CatListRoute
@Serializable
data class CatDetailsRoute(val catId: String)

@Serializable
data object SplashScreenRoute