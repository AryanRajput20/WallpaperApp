package com.example.wallpaperapp

data class UnsplashPhoto(
    val id: String,
    val urls: Urls
) {
    data class Urls(
        val small: String,
        val full: String
    )
}
