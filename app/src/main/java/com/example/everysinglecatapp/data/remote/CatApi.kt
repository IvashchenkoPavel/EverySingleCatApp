package com.example.everysinglecatapp.data.remote


import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CatApi {

    @GET("breeds")
    suspend fun getAllCats(
        @Query("limit") limit: Int,
        @Query("page") page: Int,
        @Query("order") order: String = "ASC"
    ): List<CatDto>

    @GET("breeds/{catId}")
    suspend fun getCatById(
        @Path("catId") catId: String
    ): CatDetailsDto

    companion object {
        const val BASE_URL = "https://api.thecatapi.com/v1/"
    }
}
