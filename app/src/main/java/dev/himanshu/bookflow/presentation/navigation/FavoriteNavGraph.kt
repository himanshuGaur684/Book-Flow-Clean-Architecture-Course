package dev.himanshu.bookflow.presentation.navigation

import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import dev.himanshu.bookflow.presentation.screens.favorite.FavoriteScreen
import kotlinx.serialization.Serializable

object FavoriteNavGraph : BaseNavGraph {

    sealed interface Destination {

        @Serializable
        data object Root : Destination

        @Serializable
        data object Favorite : Destination

    }


    override fun build(
        modifier: Modifier,
        navHostController: NavHostController,
        navGraphBuilder: NavGraphBuilder
    ) {
        navGraphBuilder.navigation<Destination.Root>(startDestination = Destination.Favorite) {

            composable<Destination.Favorite> {
                FavoriteScreen(modifier = modifier, onClick = { bookId ->
                    navHostController.navigate(DetailNavGraph.Destination.Detail(bookId))
                }, onBackClick = {
                    navHostController.popBackStack()
                })
            }

        }
    }
}