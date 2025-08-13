package com.example.wallpaperapp

import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputEditText
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: WallpaperApiAdapter
    private val wallpapers = mutableListOf<UnsplashPhoto>()

    private var currentPage = 1
    private var isLoading = false
    private var currentQuery: String? = null

    private lateinit var db: AppDatabase
    private lateinit var dao: FavoriteDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getDatabase(this)
        dao = db.favoriteDao()

        val searchInput = findViewById<TextInputEditText>(R.id.searchInput)
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        adapter = WallpaperApiAdapter(wallpapers) { selected ->
            val intent = Intent(this, PreviewActivity::class.java)
            intent.putExtra("imageId", selected.id)
            intent.putExtra("imageUrl", selected.urls.full)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        fetchWallpapers(currentPage)

        searchInput.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val query = v.text.toString().trim()
                if (query.isNotEmpty()) {
                    currentQuery = query
                    wallpapers.clear()
                    adapter.notifyDataSetChanged()
                    currentPage = 1
                    searchWallpapers(query, currentPage)
                }
                true
            } else false
        }

        recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(rv, dx, dy)
                val layoutManager = rv.layoutManager as GridLayoutManager
                val totalItemCount = layoutManager.itemCount
                val lastVisibleItem = layoutManager.findLastVisibleItemPosition()
                if (!isLoading && lastVisibleItem >= totalItemCount - 4) {
                    currentPage++
                    if (currentQuery != null) {
                        searchWallpapers(currentQuery!!, currentPage)
                    } else {
                        fetchWallpapers(currentPage)
                    }
                }
            }
        })
    }

    private fun fetchWallpapers(page: Int) {
        isLoading = true
        RetrofitInstance.api.getWallpapers(page, 20)
            .enqueue(object : Callback<List<UnsplashPhoto>> {
                override fun onResponse(
                    call: Call<List<UnsplashPhoto>>,
                    response: Response<List<UnsplashPhoto>>
                ) {
                    if (response.isSuccessful && response.body() != null) {
                        wallpapers.addAll(response.body()!!)
                        adapter.notifyDataSetChanged()
                    }
                    isLoading = false
                }
                override fun onFailure(call: Call<List<UnsplashPhoto>>, t: Throwable) {
                    Toast.makeText(this@MainActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                    isLoading = false
                }
            })
    }

    private fun searchWallpapers(query: String, page: Int) {
        isLoading = true
        RetrofitInstance.api.searchWallpapers(query, page, 20)
            .enqueue(object : Callback<SearchResponse> {
                override fun onResponse(
                    call: Call<SearchResponse>,
                    response: Response<SearchResponse>
                ) {
                    if (response.isSuccessful && response.body() != null) {
                        wallpapers.addAll(response.body()!!.results)
                        adapter.notifyDataSetChanged()
                    }
                    isLoading = false
                }
                override fun onFailure(call: Call<SearchResponse>, t: Throwable) {
                    Toast.makeText(this@MainActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                    isLoading = false
                }
            })
    }
}



