package com.juan.starwarsuniverseexplorer.data.remote

import com.juan.starwarsuniverseexplorer.data.model.*
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface StarWarsApiService {
    @GET("people/")
    suspend fun getPeople(@Query("search") query: String? = null): SwapiResponse<Person>
    @GET("people/{id}/")
    suspend fun getPersonDetail(@Path("id") id: String): Person

    @GET("films/")
    suspend fun getFilms(@Query("search") query: String? = null): SwapiResponse<Film>
    @GET("films/{id}/")
    suspend fun getFilmDetail(@Path("id") id: String): Film

    @GET("planets/")
    suspend fun getPlanets(@Query("search") query: String? = null): SwapiResponse<Planet>
    @GET("planets/{id}/")
    suspend fun getPlanetDetail(@Path("id") id: String): Planet

    // Naves (AHORA CON BUSCADOR)
    @GET("starships/")
    suspend fun getStarships(@Query("search") query: String? = null): SwapiResponse<Starship>
    @GET("starships/{id}/")
    suspend fun getStarshipDetail(@Path("id") id: String): Starship
}

object RetrofitClient {
    private const val BASE_URL = "https://swapi.dev/api/"

    val service: StarWarsApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(StarWarsApiService::class.java)
    }
}