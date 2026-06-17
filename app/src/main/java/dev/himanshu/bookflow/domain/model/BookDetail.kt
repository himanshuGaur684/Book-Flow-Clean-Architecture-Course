package dev.himanshu.bookflow.domain.model

data class BookDetail(
    val id: String,
    val title: String,
    val imageUrl: String,
    val authorName: String,
    val publishedDate: String,
    val description: String,

    val isFavorite: Boolean = false
)
