package com.example.khabarapp.data.remote.dto

import com.example.khabarapp.domain.model.Article

data class NewsResponse(
    val articles: List<Article>,
    val status: String,
    val totalResults: Int
)