package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.myapplication.ui.screens.RestaurantDetail.RestaurantDetailScreen
import com.example.myapplication.ui.screens.RestaurantList.RestaurantListScreen
import com.example.myapplication.ui.screens.Search.SearchScreen

@Composable
fun MainNavigation() {
    val backStack = rememberNavBackStack(Routes.Home)

    NavDisplay(
        backStack = backStack,
        onBack = {
            backStack.removeLastOrNull()
        },
        entryProvider = entryProvider {
            entry<Routes.Home> {
                RestaurantListScreen(
                    navigateToDetail = { restaurantId ->
                        backStack.add(
                            Routes.RestaurantDetail(
                                restaurantId)
                        )
                    },
                    navigateToSearch = {
                        backStack.add(Routes.Search)
                    }
                )
            }
            entry<Routes.RestaurantDetail> { key ->
                RestaurantDetailScreen(
                    restaurantId = key.restaurantId,
                    navigateBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }
            entry<Routes.Search> {
                SearchScreen(
                  navigateBack = {
                      backStack.removeLastOrNull()
                  },
                    navigateToDetail = { restaurantId ->
                        backStack.add(
                            Routes.RestaurantDetail(
                                restaurantId
                            )
                        )
                    }
                )
            }
        }
    )
}