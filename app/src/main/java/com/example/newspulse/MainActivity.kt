package com.example.newspulse

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import com.example.newspulse.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        loadNews()
        binding.swipeRefresh.setOnRefreshListener {
            loadNews()
            binding.swipeRefresh.isRefreshing = false
        }
    }

    private fun loadNews() {

        RetrofitInstance.api.getNews(apiKey = "0068172daf3b4a00863dbc372c08aed9")
            .enqueue(object : Callback<News> {

                override fun onResponse(call: Call<News>, response: Response<News>) {

                    val articles = response.body()?.articles.orEmpty()
                        .filter { it.title != "[Removed]" }

                    showNews(ArrayList(articles))

                    binding.progressBar.isVisible = false
                    binding.swipeRefresh.isRefreshing = false
                }

                override fun onFailure(call: Call<News>, t: Throwable) {

                    binding.progressBar.isVisible = false
                    binding.swipeRefresh.isRefreshing = false

                    Toast.makeText(
                        this@MainActivity,
                        "Failed to load news 😢",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }

    private fun showNews(articles: ArrayList<Article>){
        val adapter = NewsAdapter(articles)
        binding.articleList.adapter = adapter
        binding.progressBar.isVisible= false

    }
}