package dev.himanshu.bookflow.presentation.navigation

import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import dev.himanshu.bookflow.presentation.screens.search.SearchScreen
import kotlinx.serialization.Serializable

object SearchNavGraph : BaseNavGraph {
    override fun build(
        modifier: Modifier,
        navHostController: NavHostController,
        navGraphBuilder: NavGraphBuilder
    ) {
        navGraphBuilder.navigation<Destination.Root>(startDestination = Destination.Search) {

            composable<Destination.Search> {
                SearchScreen(
                    modifier = modifier,
                    onClick = { movieId ->
                        navHostController.navigate(DetailNavGraph.Destination.Detail(movieId))
                    },
                    onFloatingActionClick = {
                        navHostController.navigate(FavoriteNavGraph.Destination.Favorite)
                    })
            }

        }
    }

    sealed interface Destination {
        @Serializable
        data object Root : Destination

        @Serializable
        data object Search : Destination
    }


}