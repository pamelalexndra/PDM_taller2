package com.example.myapplication.ui.screens.RestaurantDetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repositories.RestaurantApiRepository
import com.example.myapplication.data.repositories.RestaurantRepository
import kotlinx.coroutines.flow.MutableStateFlow
import com.example.myapplication.model.Restaurant
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RestaurantDetailViewModel : ViewModel() {

    private val repository: RestaurantRepository = RestaurantApiRepository()

    private val _restaurant = MutableStateFlow<Restaurant?>(null)
    val restaurant = _restaurant.asStateFlow()

    private val _loading = MutableStateFlow<Boolean>(false)
    val loading = _loading.asStateFlow()

    fun loadRestaurant(id: Int) {
        viewModelScope.launch {
            _loading.value = true
            _restaurant.value = repository.getRestaurantById(id)
            _loading.value = false
        }
    }

}