package org.example.project.data.service

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.example.project.data.models.Article
import org.example.project.data.models.ArticleListResponse

class ApiService {

    val httpClient = HttpClient{
        install(ContentNegotiation){ // to handle request and response format
            json(
                Json {
                    ignoreUnknownKeys = true
                    useAlternativeNames = false
                }
            )
        }
    }


    suspend fun getArticles() : List<Article> {
        val request = httpClient.get("$BASE_URL/articles/?format=json")
        val response = request.body<ArticleListResponse>().articles
        return response
    }



    companion object {
        const val BASE_URL = "https://api.spaceflightnewsapi.net/v4/articles/?format=json"
    }
}