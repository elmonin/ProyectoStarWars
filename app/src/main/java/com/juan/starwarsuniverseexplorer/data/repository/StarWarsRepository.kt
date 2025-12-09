package com.juan.starwarsuniverseexplorer.data.repository

import com.juan.starwarsuniverseexplorer.data.model.*
import com.juan.starwarsuniverseexplorer.data.remote.RetrofitClient

class StarWarsRepository {
    private val api = RetrofitClient.service

    suspend fun getPeople(query: String? = null) = api.getPeople(query).results
    suspend fun getPersonDetail(id: String) = api.getPersonDetail(id)

    suspend fun getFilms(query: String? = null) = api.getFilms(query).results
    suspend fun getFilmDetail(id: String) = api.getFilmDetail(id)

    suspend fun getPlanets(query: String? = null) = api.getPlanets(query).results
    suspend fun getPlanetDetail(id: String) = api.getPlanetDetail(id)

    suspend fun getStarships(query: String? = null) = api.getStarships(query).results
    suspend fun getStarshipDetail(id: String) = api.getStarshipDetail(id)
}