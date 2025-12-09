package com.juan.starwarsuniverseexplorer.data.model

import com.google.gson.annotations.SerializedName

data class SwapiResponse<T>(
    val count: Int,
    val results: List<T>
)

data class Person(
    val name: String,
    val height: String,
    val mass: String,
    val gender: String,
    @SerializedName("homeworld") val homeworldUrl: String,
    @SerializedName("url") val url: String
) {
    val id: String get() = url.filter { it.isDigit() }
}

data class Film(
    val title: String,
    @SerializedName("episode_id") val episodeId: Int,
    @SerializedName("opening_crawl") val openingCrawl: String,
    val director: String,
    val producer: String,
    @SerializedName("release_date") val releaseDate: String,
    @SerializedName("url") val url: String
) {
    val id: String get() = url.filter { it.isDigit() }
}

data class Planet(
    val name: String,
    val climate: String,
    val terrain: String,
    val population: String,
    val diameter: String,
    @SerializedName("url") val url: String
) {
    val id: String get() = url.filter { it.isDigit() }
}

data class Starship(
    val name: String,
    val model: String,
    val manufacturer: String,
    val passengers: String,
    @SerializedName("url") val url: String
) {
    val id: String get() = url.filter { it.isDigit() }
}