package com.example.flixster


import com.google.gson.annotations.SerializedName
private  const val  IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500/"

class Movie {
    @SerializedName("title")      @JvmField var title: String? = null
    @SerializedName("overview")   @JvmField var overview: String? = null
    @SerializedName("poster_path")@JvmField var posterPath: String? = null

    fun fullPosterUrl(): String? = posterPath?.let { IMAGE_BASE_URL + it.trimStart('/') }
}