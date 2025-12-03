package com.example.raffipertemuan7

import com.google.gson.annotations.SerializedName

data class Book(
    val title: String?,
    @SerializedName("original_title")
    val originalTitle: String?,
    val releaseDate: String?,
    val pages: Int?,
    val cover: String?,
    val description: String?
) : java.io.Serializable