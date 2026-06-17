package dev.himanshu.bookflow.presentation.screens.details.component

import android.text.Html
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.himanshu.bookflow.presentation.screens.details.BookDetailUiModel

@Composable
fun VolumeInformation(bookDetailUiModel: BookDetailUiModel) {
    Column(
        modifier = Modifier
            .padding(top = 12.dp)
            .padding(horizontal = 12.dp)
            .fillMaxWidth()
    )
    {
        Spacer(Modifier.height(10.dp))
        Text(
            bookDetailUiModel.title,
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(12.dp))

        Text(
            "Author: " + bookDetailUiModel.authorName,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(8.dp))
        Text(
            "Published Date: " + bookDetailUiModel.publishedDate,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(8.dp))
        Text(
            Html.fromHtml(bookDetailUiModel.description).toString()
        )

        Spacer(Modifier.height(120.dp))
    }
}