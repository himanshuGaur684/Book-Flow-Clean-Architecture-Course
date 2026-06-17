package dev.himanshu.bookflow.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import dev.himanshu.bookflow.presentation.navigation.BaseNavGraph
import dev.himanshu.bookflow.presentation.navigation.DetailNavGraph
import dev.himanshu.bookflow.presentation.navigation.FavoriteNavGraph
import dev.himanshu.bookflow.presentation.navigation.SearchNavGraph
import dev.himanshu.bookflow.presentation.ui.theme.BookFlowTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val navHostController = rememberNavController()
            BookFlowTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navHostController,
                        startDestination = SearchNavGraph.Destination.Root
                    ) {
                        listOf<BaseNavGraph>(
                            SearchNavGraph,
                            DetailNavGraph,
                            FavoriteNavGraph
                        ).forEach {
                            it.build(
                                modifier = Modifier
                                    .padding(innerPadding)
                                    .fillMaxSize(),
                                navHostController = navHostController,
                                navGraphBuilder = this
                            )
                        }
                    }


                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BookFlowTheme {
        Greeting("Android")
    }
}