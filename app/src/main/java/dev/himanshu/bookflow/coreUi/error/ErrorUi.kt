package dev.himanshu.bookflow.coreUi.error

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

object ErrorUi {

    @Composable
    fun Simple(modifier: Modifier = Modifier, message: String) {
        CenterText(modifier = modifier, message = message)
    }

}