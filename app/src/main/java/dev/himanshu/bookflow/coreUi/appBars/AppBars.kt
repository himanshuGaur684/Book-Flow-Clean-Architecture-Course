package dev.himanshu.bookflow.coreUi.appBars

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

object AppBars {


    @Composable
    fun IconWithCenter(
        modifier: Modifier = Modifier,
        title: String,
        icon: ImageVector
    ) {
        IconWithCenterText(
            modifier = modifier, title = title, icon = icon
        )
    }

    @Composable
    fun BoxScope.NavigationBackWithAction(
        modifier: Modifier = Modifier,
        imageVector: ImageVector,
        onBackClick: () -> Unit,
        onActionClick: () -> Unit
    ) {
        ArrowBackWithOneActionButton(
            modifier = modifier,
            imageVector = imageVector,
            onBackClick = onBackClick,
            onActionClick = onActionClick
        )
    }


}