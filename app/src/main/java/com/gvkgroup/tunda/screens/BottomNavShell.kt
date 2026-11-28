package com.gvkgroup.tunda.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardTravel
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.gvkgroup.tunda.routes.CartRoute
import com.gvkgroup.tunda.routes.HomeRoute
import com.gvkgroup.tunda.routes.OrdersRoute
import com.gvkgroup.tunda.routes.PaymentSuccessFullRoute
import com.gvkgroup.tunda.routes.ProductDetailRoute
import com.gvkgroup.tunda.ui.theme.CreamOrange

@Composable
fun BottomNavShell(modifier: Modifier = Modifier, rootNavController: NavHostController) {

    val bottomNavController= rememberNavController()

    Scaffold(
        bottomBar = {
            BottomAppBar(containerColor = Color.White, contentColor = CreamOrange) {
                val navBackStackEntry by bottomNavController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                NavigationBarItem(
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = CreamOrange.copy(0.3f)
                    ),
                    selected = currentDestination?.hierarchy?.any { it.hasRoute<HomeRoute>() } == true,
                    onClick = {
                        bottomNavController.navigate(HomeRoute)
                    },
                    label = {
                        Text("Catalogue",color = Color.Black)
                    },
                    icon = {
                        Icon(Icons.Default.GridView,
                        tint = if(currentDestination?.hierarchy?.any { it.hasRoute<HomeRoute>() } == true) CreamOrange else Color.Black,
                        contentDescription = "")}
                )

                NavigationBarItem(
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = CreamOrange.copy(0.3f)
                    ),
                    selected = currentDestination?.hierarchy?.any { it.hasRoute<CartRoute>() } == true,
                    onClick = {
                        bottomNavController.navigate(CartRoute)
                    },
                    label = {
                        Text("Cart",color = Color.Black)
                    },
                    icon = {Icon(Icons.Default.CardTravel, contentDescription = "",
                        tint = if(currentDestination?.hierarchy?.any { it.hasRoute<CartRoute>() } == true) CreamOrange else Color.Black,
                    )}
                )

                NavigationBarItem(
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = CreamOrange.copy(0.3f)
                    ),
                    selected = currentDestination?.hierarchy?.any { it.hasRoute<OrdersRoute>() } == true,
                    onClick = {
                        bottomNavController.navigate(OrdersRoute)
                    },
                    label = {
                        Text("Orders",color = Color.Black)
                    },
                    icon = {Icon(Icons.Default.ShoppingCart, contentDescription = "",
                        tint = if(currentDestination?.hierarchy?.any { it.hasRoute<OrdersRoute>() } == true) CreamOrange else Color.Black,
                    )}
                )
            }

        }
    ) { contentPadding ->
        NavHost(
            modifier = Modifier.padding(contentPadding),
            startDestination = HomeRoute,
            navController = bottomNavController
        ){
            composable<HomeRoute>{
                HomeScreen(
                    onItemClick = { product ->
                        rootNavController.navigate(
                            ProductDetailRoute(
                                image = product.icon,
                                title = product.title,
                                location = product.location,
                                price = product.price.toString()
                            )
                        )
                    }
                )
            }

            composable<CartRoute>{
                CartScreen(
                    onPaymentSuccess = {
                        rootNavController.navigate(PaymentSuccessFullRoute)
                    },
                )
            }
            composable<OrdersRoute>{
                OrdersScreen(
                    onBackClick = {
                        rootNavController.popBackStack()
                    }
                )
            }



        }

    }


}