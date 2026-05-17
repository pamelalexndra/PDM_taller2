package com.example.myapplication.ui.screens.RestaurantList

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repositories.RestaurantApiRepository
import com.example.myapplication.data.repositories.RestaurantRepository
import com.example.myapplication.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RestaurantListViewModel : ViewModel() {
    private val repository : RestaurantRepository = RestaurantApiRepository()

    private val _restaurants = MutableStateFlow<List<Restaurant>>(emptyList())
    val restaurants = _restaurants.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    init {
        loadRestaurants()
    }

    private fun loadRestaurants() {
        viewModelScope.launch {
            _loading.value = true
            _restaurants.value = repository.getRestaurants()
            _loading.value = false
        }
    }

}