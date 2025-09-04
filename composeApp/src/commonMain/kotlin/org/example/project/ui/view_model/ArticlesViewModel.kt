package org.example.project.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.example.project.data.service.ApiService
import org.example.project.ui.ArticlesState

class ArticlesViewModel(private val apiService: ApiService) : ViewModel(){

    private var _articlesState = MutableStateFlow(ArticlesState())
    var articlesState : StateFlow<ArticlesState> = _articlesState.asStateFlow()

    init {
        loadArticles()
    }

    private  fun loadArticles() {
        viewModelScope.launch(Dispatchers.Default) {
            try {
                _articlesState.value = _articlesState.value.copy(isLoading = true, error = null)
                val articles = apiService.getArticles()
                _articlesState.value = _articlesState.value.copy(
                    articlesListState = articles,
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _articlesState.value = _articlesState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error occurred"
                )
            }
        }
    }

    fun retry() {
        loadArticles()
    }
}