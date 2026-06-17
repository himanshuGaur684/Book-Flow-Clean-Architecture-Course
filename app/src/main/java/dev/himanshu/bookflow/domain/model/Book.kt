package dev.himanshu.bookflow.domain.model

data class Book(
    val id: String,
    val title: String,
    val authorName: String,
    val publishDate: String,
    val imageUrl: String
)
