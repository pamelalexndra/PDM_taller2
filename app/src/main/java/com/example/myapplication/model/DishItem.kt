package com.example.myapplication.model

enum class SearchMode { RESTAURANTS, DISHES }

data class DishItem(
    val dish: Dish,
    val restaurantId: Int,
    val restaurantName: String
)