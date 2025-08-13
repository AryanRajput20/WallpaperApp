package com.example.wallpaperapp

import androidx.room.*

@Dao
interface FavoriteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: FavoriteWallpaper)

    @Delete
    suspend fun removeFavorite(favorite: FavoriteWallpaper)

    @Query("SELECT * FROM favorites")
    suspend fun getAllFavorites(): List<FavoriteWallpaper>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE id = :id)")
    suspend fun isFavorite(id: String): Boolean
}




