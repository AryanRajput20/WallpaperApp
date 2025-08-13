package com.example.wallpaperapp

import android.content.Context
import java.util.*

object ApiKeyProvider {
    fun getUnsplashApiKey(context: Context): String {
        val properties = Properties()
        val inputStream = context.assets.open("unsplash.properties")
        properties.load(inputStream)
        return properties.getProperty("unsplash_access_key") ?: ""
    }
}
