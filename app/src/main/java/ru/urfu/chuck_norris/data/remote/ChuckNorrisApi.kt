package ru.urfu.chuck_norris.data.remote

import retrofit2.http.GET
import retrofit2.http.Header

interface ChuckNorrisApi {
    @GET("chucknorris")
    suspend fun getJoke(
        @Header("X-Api-Key") apiKey: String
    ): JokeDto
}


