package com.example.wallpaperapp

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import kotlinx.coroutines.launch

class PreviewActivity : AppCompatActivity() {

    private lateinit var favoriteDao: FavoriteDao
    private var imageId: String = ""
    private var imageUrl: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preview)

        val db = AppDatabase.getDatabase(this)
        favoriteDao = db.favoriteDao()

        imageId = intent.getStringExtra("imageId") ?: ""
        imageUrl = intent.getStringExtra("imageUrl") ?: ""

        val imageView = findViewById<ImageView>(R.id.previewImage)
        val favButton = findViewById<Button>(R.id.btnFavorite)

        Glide.with(this).load(imageUrl).into(imageView)

        lifecycleScope.launch {
            val isFav = favoriteDao.isFavorite(imageId)
            favButton.text = if (isFav) "Remove Favorite" else "Add to Favorite"
        }

        favButton.setOnClickListener {
            lifecycleScope.launch {
                val isFav = favoriteDao.isFavorite(imageId)
                if (isFav) {
                    favoriteDao.removeFavorite(FavoriteWallpaper(imageId, imageUrl))
                    favButton.text = "Add to Favorite"
                } else {
                    favoriteDao.addFavorite(FavoriteWallpaper(imageId, imageUrl))
                    favButton.text = "Remove Favorite"
                }
            }
        }
    }
}




