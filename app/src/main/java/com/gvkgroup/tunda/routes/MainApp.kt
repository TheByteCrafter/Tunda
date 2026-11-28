package com.gvkgroup.tunda.routes

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.gvkgroup.tunda.screens.BottomNavShell
import com.gvkgroup.tunda.screens.CompleteOnboardingScreen
import com.gvkgroup.tunda.screens.OnBoardingScreen
import com.gvkgroup.tunda.screens.PaymentSuccessFullScreen
import com.gvkgroup.tunda.screens.ProductDetailScreen
import com.gvkgroup.tunda.screens.SplashScreen

@Composable
fun TundaApp(modifier: Modifier = Modifier) {
    val navController=rememberNavController()

    NavHost(
        startDestination= StartRoute,
        navController=navController
    ){
        composable<StartRoute>{
            SplashScreen(
                onSplashSpinned = {
                    navController.navigate(OnBoardingRoute)
                }
            )
        }

        composable<OnBoardingRoute>{
            OnBoardingScreen(
                onExploreFreshHarvest = {
                    navController.navigate(CompleteOnBoardingRoute)
                }
            )
        }

        composable<CompleteOnBoardingRoute>{
            CompleteOnboardingScreen(
                onCompleteOnboarding = {
                    navController.navigate(MainRoute)
                }
            )
        }

        composable<MainRoute>{
            BottomNavShell(
                rootNavController = navController
            )
        }

        composable<PaymentSuccessFullRoute> {
            PaymentSuccessFullScreen {
                navController.popBackStack()
            }
        }

        composable<ProductDetailRoute>{ backStackEntry ->
            val productRoute = backStackEntry.toRoute<ProductDetailRoute>()
            ProductDetailScreen(
                image = productRoute.image,
                title = productRoute.title,
                location = productRoute.location,
                price = productRoute.price,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}