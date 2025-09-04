package org.example.project.ui

import org.example.project.data.models.Article

data class ArticlesState(
    var articlesListState: List<Article> = emptyList<Article>(),
    var isLoading: Boolean = true,
    var error: String? = null
)