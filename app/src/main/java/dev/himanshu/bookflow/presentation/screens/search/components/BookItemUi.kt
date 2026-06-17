package dev.himanshu.bookflow.presentation.screens.search.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import dev.himanshu.bookflow.presentation.screens.search.BookUiModel

@Composable
fun BookItemUi(
    item: BookUiModel,
    onClick: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .padding(12.dp)
            .fillMaxWidth()
            .background(
                color = Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 1.dp,
                color = Color.LightGray,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(12.dp)
    )
    {

        SubcomposeAsyncImage(
            model = item.imageUrl, contentDescription = null,
            modifier = Modifier
                .height(150.dp)
                .width(100.dp)
                .clip(shape = RoundedCornerShape(12.dp))
                .background(
                    color = Color.Transparent,
                    shape = RoundedCornerShape(12.dp)
                ),
            loading = {
                Box(
                    modifier = Modifier
                        .height(150.dp)
                        .width(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }, error = {
                Box(
                    modifier = Modifier
                        .height(150.dp)
                        .width(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Error,
                        contentDescription = null
                    )
                }
            })
        Spacer(Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Spacer(Modifier.height(12.dp))
            Text(
                item.title,
                modifier = Modifier.clickable {
                    onClick(item.id)
                }, style = MaterialTheme.typography.titleLarge
            )

            Spacer(Modifier.height(12.dp))
            Text(
                item.authorName,
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(Modifier.height(8.dp))
            Text(item.publishDate)
        }
    }
}