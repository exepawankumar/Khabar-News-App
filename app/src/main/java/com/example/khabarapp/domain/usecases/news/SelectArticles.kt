package com.example.khabarapp.domain.usecases.news

import com.example.khabarapp.data.local.NewsDao
import com.example.khabarapp.domain.model.Article
import com.example.khabarapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class SelectArticles (
    private val newsRepository: NewsRepository
){
    operator fun invoke(): Flow<List<Article>> {
        return newsRepository.selectArticles()
    }
}
