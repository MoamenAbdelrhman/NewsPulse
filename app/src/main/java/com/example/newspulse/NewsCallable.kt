package com.example.newspulse

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsCallable {

    @GET("v2/top-headlines")
    fun getNews(
        @Query("country") country: String = "us",
        @Query("category") category: String = "general",
        @Query("pageSize") pageSize: Int = 30,
        @Query("apiKey") apiKey: String
    ): Call<News>

}