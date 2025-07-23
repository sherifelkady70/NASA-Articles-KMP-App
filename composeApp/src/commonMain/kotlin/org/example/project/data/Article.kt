package org.example.project.data

import kotlinx.datetime.Instant
import kotlin.time.ExperimentalTime

data class Article @OptIn(ExperimentalTime::class) constructor(
    val id: Long,
    val title: String,
    val url: String,
    val imageUrl: String,
    val newsSite: String,
    val summary: String,
    val publishedAt: Instant,
    val updatedAt: Instant,
)