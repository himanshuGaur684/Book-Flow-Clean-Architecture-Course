package dev.himanshu.bookflow.presentation.screens.search.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun SearchField(
    modifier: Modifier = Modifier,
    query: String,
    onQueryChange: (String) -> Unit
) {
    OutlinedTextField(
        value = query, onValueChange = onQueryChange,
        modifier = modifier
            .padding(horizontal = 12.dp)
            .fillMaxWidth(),
        placeholder = {
            Text("Search here...", color = Color.LightGray)
        },
        singleLine = true,
        shape = RoundedCornerShape(12.dp)
    )
}