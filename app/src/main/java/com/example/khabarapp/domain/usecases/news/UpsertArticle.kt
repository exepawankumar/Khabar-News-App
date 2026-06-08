package com.example.khabarapp.domain.usecases.news

import com.example.khabarapp.data.local.NewsDao
import com.example.khabarapp.domain.model.Article
import com.example.khabarapp.domain.repository.NewsRepository

class UpsertArticle(
    private val newsRepository: NewsRepository
){
    suspend operator fun invoke(article: Article){
        newsRepository.upsertArticle(article)
    }
}
