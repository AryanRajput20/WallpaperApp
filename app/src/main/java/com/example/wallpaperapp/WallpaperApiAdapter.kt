package com.example.wallpaperapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class WallpaperApiAdapter(
    private val wallpapers: List<UnsplashPhoto>,
    private val onClick: (UnsplashPhoto) -> Unit
) : RecyclerView.Adapter<WallpaperApiAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.wallpaperImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wallpaper, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val wallpaper = wallpapers[position]
        Glide.with(holder.imageView.context)
            .load(wallpaper.urls.small)
            .into(holder.imageView)

        holder.itemView.setOnClickListener { onClick(wallpaper) }
    }

    override fun getItemCount() = wallpapers.size
}
