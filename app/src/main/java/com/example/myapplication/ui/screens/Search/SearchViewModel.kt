package com.example.myapplication.ui.screens.Search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repositories.RestaurantApiRepository
import com.example.myapplication.data.repositories.RestaurantRepository
import com.example.myapplication.model.Restaurant
import com.example.myapplication.model.DishItem
import com.example.myapplication.model.SearchMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {

    private val repository: RestaurantRepository = RestaurantApiRepository()

    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    private val _searchMode = MutableStateFlow(SearchMode.RESTAURANTS)
    val searchMode = _searchMode.asStateFlow()

    private val _results = MutableStateFlow<List<Restaurant>>(emptyList())
    val results = _results.asStateFlow()

    private val _dishResults = MutableStateFlow<List<DishItem>>(emptyList())
    val dishResults = _dishResults.asStateFlow()

    private var allRestaurants: List<Restaurant> = emptyList()

    init {
        loadRestaurants()
    }

    private fun loadRestaurants() {
        viewModelScope.launch {
            allRestaurants = repository.getRestaurants()
            _results.value = allRestaurants

            _dishResults.value = allRestaurants.flatMap { restaurant ->
                restaurant.menu.map { dish ->
                    DishItem(dish, restaurant.id, restaurant.name)
                }
            }
        }
    }

    fun onSearchModeChange(newMode: SearchMode) {
        _searchMode.value = newMode
    }

    fun onQueryChange(newQuery: String) {
        _query.value = newQuery

        if (newQuery.isBlank()) {
            _results.value = allRestaurants
            _dishResults.value = allRestaurants.flatMap { restaurant ->
                restaurant.menu.map { dish ->
                    DishItem(dish, restaurant.id, restaurant.name)
                }
            }
            return
        }

        _results.value = allRestaurants.filter { restaurant ->
            val matchesName = restaurant.name.contains(newQuery, ignoreCase = true)
            val matchesDish = restaurant.menu.any { dish ->
                dish.name.contains(newQuery, ignoreCase = true)
            }
            matchesName || matchesDish
        }

        _dishResults.value = allRestaurants.flatMap { restaurant ->
            restaurant.menu
                .filter { dish ->
                    dish.name.contains(newQuery, ignoreCase = true) ||
                            dish.description.contains(newQuery, ignoreCase = true)
                }
                .map { dish ->
                    DishItem(dish, restaurant.id, restaurant.name)
                }
        }
    }
}