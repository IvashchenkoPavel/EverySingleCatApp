package com.example.everysinglecatapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.everysinglecatapp.navigation.CatDetailsRoute
import com.example.everysinglecatapp.navigation.CatListRoute
import com.example.everysinglecatapp.navigation.SplashScreenRoute
import com.example.everysinglecatapp.presentation.SplashScreen
import com.example.everysinglecatapp.presentation.catdetails.CatDetailScreen
import com.example.everysinglecatapp.presentation.catdetails.CatDetailsViewModel
import com.example.everysinglecatapp.presentation.catlist.CatScreen
import com.example.everysinglecatapp.presentation.catlist.CatListViewModel
import com.example.everysinglecatapp.ui.theme.EverySingleCatAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EverySingleCatAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val viewModel = hiltViewModel<CatListViewModel>()

                    NavHost(navController = navController, startDestination = SplashScreenRoute) {
                        composable<SplashScreenRoute> {
                            SplashScreen(navController)
                        }
                        composable<CatListRoute> {
                            val cats = viewModel.catPagingFlow.collectAsLazyPagingItems()
                            CatScreen(cats = cats) { id ->
                                id?.let { navController.navigate(CatDetailsRoute(catId = it)) }
                            }
                        }
                        composable<CatDetailsRoute> { backStack ->
                            val route: CatDetailsRoute = backStack.toRoute()
                            val catDetailsViewModel = hiltViewModel<CatDetailsViewModel>()
                            CatDetailScreen(catId = route.catId, catDetailsViewModel) {
                                navController.popBackStack()
                            }
                        }
                    }
                }
            }
        }
    }
}
