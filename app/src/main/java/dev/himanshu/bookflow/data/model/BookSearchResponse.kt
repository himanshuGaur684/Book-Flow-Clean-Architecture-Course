package dev.himanshu.bookflow.data.model

data class BookSearchResponse(
    val items: List<ItemDto>?,
    val kind: String?,
    val totalItems: Int
)