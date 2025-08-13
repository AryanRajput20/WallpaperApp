package com.example.wallpaperapp

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface UnsplashApi {

    @Headers("Accept-Version: v1", "Authorization: Client-ID SxXn__-05SCCuqqiefSTw-PZ0E9j7k2ziv-PUOxHwNo ")
    @GET("photos")
    fun getWallpapers(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int
    ): Call<List<UnsplashPhoto>>

    @Headers("Accept-Version: v1", "Authorization: Client-ID SxXn__-05SCCuqqiefSTw-PZ0E9j7k2ziv-PUOxHwNo")
    @GET("search/photos")
    fun searchWallpapers(
        @Query("query") query: String,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int
    ): Call<SearchResponse>
}






