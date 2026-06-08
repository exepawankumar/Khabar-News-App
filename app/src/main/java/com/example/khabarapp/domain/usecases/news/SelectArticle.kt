package com.example.khabarapp.domain.usecases.news

import com.example.khabarapp.data.local.NewsDao
import com.example.khabarapp.domain.model.Article
import com.example.khabarapp.domain.repository.NewsRepository

class SelectArticle  (
    private val newsRepository: NewsRepository
){
    suspend operator fun invoke(url: String): Article?{
        return newsRepository.selectArticle(url)
    }
}