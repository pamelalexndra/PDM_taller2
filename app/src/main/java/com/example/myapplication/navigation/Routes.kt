package com.example.myapplication.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes : NavKey {
    @Serializable
    data object Home : Routes()

    @Serializable
    data class RestaurantDetail(
        val restaurantId: Int
    ) : Routes()

    @Serializable
    data object Search : Routes()
}