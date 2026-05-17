package com.example.myapplication.data.repositories

import com.example.myapplication.dummy.sampleRestaurants
import com.example.myapplication.model.Restaurant
import kotlinx.coroutines.delay

class RestaurantApiRepository : RestaurantRepository {
    override suspend fun getRestaurantById(id: Int): Restaurant? {
        delay(2000)
        return sampleRestaurants.find { it.id == id }
    }

    override suspend fun getRestaurants(): List<Restaurant> {
        delay(2000)
        return sampleRestaurants
    }
}