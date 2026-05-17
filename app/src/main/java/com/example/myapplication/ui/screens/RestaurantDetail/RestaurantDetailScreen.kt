package com.example.myapplication.ui.screens.RestaurantDetail

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RestaurantDetailScreen(
    restaurantId: Int,
    navigateBack: () -> Unit

) {

    val viewModel: RestaurantDetailViewModel = viewModel()

    val restaurant by viewModel.restaurant.collectAsState()

    val loading by viewModel.loading.collectAsState()

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.loadRestaurant(
            restaurantId
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        restaurant?.name
                            ?: "Restaurant"
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = navigateBack
                    ) {

                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }

    ) { padding ->
        if (loading) {
            Box(
                modifier = Modifier
                    .fillMaxSize(),

                contentAlignment =
                    androidx.compose.ui.Alignment.Center
            ) {
                CircularProgressIndicator()
            }

        } else {
            restaurant?.let { currentRestaurant ->
                LazyColumn(
                    modifier = Modifier
                        .padding(padding)
                        .padding(16.dp)

                ) {
                    item {
                        AsyncImage(
                            model = currentRestaurant.imageUrl,
                            contentDescription = currentRestaurant.name,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = currentRestaurant.name,
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(text = currentRestaurant.description)

                        Spacer(modifier = Modifier.height(24.dp))

                        Text(text = "Menú", style = MaterialTheme.typography.titleLarge)

                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    items(currentRestaurant.menu) { dish ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp)
                        ) {

                            Column(
                                modifier = Modifier
                                    .padding(16.dp)
                            ) {
                                AsyncImage(
                                    model = dish.imageUrl,
                                    contentDescription = dish.name,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(180.dp)
                                )

                                Spacer(modifier = Modifier.height(12.dp))
                                Text(text = dish.name, style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = dish.description)
                                Spacer(modifier = Modifier.height(12.dp))

                                Button(
                                    onClick = {
                                        Toast.makeText(
                                            context,
                                            "${dish.name} agregado al carrito",

                                            Toast.LENGTH_SHORT

                                        ).show()
                                    }
                                ) {
                                    Text("Agregar al carrito")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}