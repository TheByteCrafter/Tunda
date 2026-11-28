package com.gvkgroup.tunda.routes

import kotlinx.serialization.Serializable

@Serializable
data object StartRoute

@Serializable
data object OnBoardingRoute


@Serializable
data object CompleteOnBoardingRoute

@Serializable
data object MainRoute


//* Bottom Bar screen routes
@Serializable
data object HomeRoute


@Serializable
data object PaymentSuccessFullRoute

@Serializable
data object CartRoute


@Serializable
data object OrdersRoute


@Serializable
data class ProductDetailRoute(
    val image:Int,
    val title:String,
    val location:String,
    val price:String
)