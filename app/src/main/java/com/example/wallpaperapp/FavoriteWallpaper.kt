package com.example.wallpaperapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteWallpaper(
    @PrimaryKey val id: String,
    val imageUrl: String
)




