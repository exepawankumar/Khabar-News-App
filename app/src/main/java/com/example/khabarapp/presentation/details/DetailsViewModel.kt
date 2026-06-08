package com.example.khabarapp.presentation.details

import android.util.Log
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.khabarapp.domain.model.Article
import com.example.khabarapp.domain.usecases.news.NewsUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val newsUseCases: NewsUseCases
): ViewModel() {

    var sideEffect by mutableStateOf<String?>(null)
        private set


    fun onEvent(event: DetailsEvent){
        when(event){
            is DetailsEvent.UpsertDeleteArticle ->{
                viewModelScope.launch {

                    val article = newsUseCases.selectArticle(event.article.url)


                    if(article == null) {

                        upsertArticle(event.article)
                    }else{

                        deleteArticle(event.article)
                    }
                }
            }
            is DetailsEvent.RemoveSideEffect -> {
                sideEffect = null
            }
        }
    }

    private suspend fun deleteArticle(article: Article) {
        newsUseCases.deleteArticle(article = article)
        sideEffect = "Article Deleted"
    }

    private suspend fun upsertArticle(article: Article) {
        try {

            if (article.url.isBlank()) {
                sideEffect = "Invalid URL"
                return
            }

            newsUseCases.upsertArticle(article)
            sideEffect = "Article Saved"

        } catch (e: Exception) {
            Log.e("BOOKMARK_DEBUG", "Save failed", e)
            sideEffect = "You cannot bookmark this article"
        }
    }
}