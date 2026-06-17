package dev.himanshu.bookflow.coreDatabase.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class BookEntity(
    @PrimaryKey(autoGenerate = false)
    val id: String,
    val imageUrl: String,
    val title: String,
)
