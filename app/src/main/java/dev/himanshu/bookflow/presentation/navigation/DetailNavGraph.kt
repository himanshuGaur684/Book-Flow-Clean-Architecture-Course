package dev.himanshu.bookflow.presentation.navigation

import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import dev.himanshu.bookflow.presentation.screens.details.DetailsScreen
import kotlinx.serialization.Serializable

object DetailNavGraph : BaseNavGraph {

    sealed interface Destination {

        @Serializable
        data object Root : Destination


        @Serializable
        data class Detail(
            val id: String
        ) : Destination
    }


    override fun build(
        modifier: Modifier,
        navHostController: NavHostController,
        navGraphBuilder: NavGraphBuilder
    ) {
        navGraphBuilder.navigation<DetailNavGraph.Destination.Root>(
            startDestination = DetailNavGraph.Destination.Detail::class
        ) {

            composable<Destination.Detail> {
                DetailsScreen(
                    modifier = modifier,
                    onBackClick = { navHostController.popBackStack() })
            }

        }
    }
}