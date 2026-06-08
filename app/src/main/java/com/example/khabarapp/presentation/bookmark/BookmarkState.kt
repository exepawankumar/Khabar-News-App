package com.example.khabarapp.presentation.bookmark

import com.example.khabarapp.domain.model.Article

data class BookmarkState(
    val articles: List<Article> = emptyList()
)