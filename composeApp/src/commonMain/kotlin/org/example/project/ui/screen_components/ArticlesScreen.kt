package org.example.project.ui.screen_components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.datetime.Instant
import org.example.project.data.models.Article
import org.example.project.ui.view_model.ArticlesViewModel
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Composable
fun ArticlesScreen(){
    val viewModel = koinViewModel<ArticlesViewModel>()
    val state = viewModel.articlesState.collectAsStateWithLifecycle()
    
    when {
        state.value.isLoading -> {
            Box(
                modifier = androidx.compose.ui.Modifier.fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        state.value.error != null -> {
           ErrorScreen(state.value.error!!,viewModel)
        }
        else -> {
            ArticleListContent(state.value.articlesListState)
        }
    }
}


@Composable
fun ErrorScreen(message : String , viewModel : ArticlesViewModel){
    Column(
        modifier = androidx.compose.ui.Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Text(
            text = "Error: $message",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error
        )
        Button(
            onClick = { viewModel.retry() },
            modifier = androidx.compose.ui.Modifier.padding(top = 16.dp)
        ) {
            Text("Retry")
        }
    }
}