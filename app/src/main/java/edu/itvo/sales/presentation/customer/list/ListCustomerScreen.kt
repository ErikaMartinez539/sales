package edu.itvo.sales.presentation.customer.list

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import kotlinx.coroutines.flow.collectLatest
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add

@Composable
fun ListCustomerScreen(
    navController: NavController,
    viewModel: ListCustomerViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(true) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                is ListCustomerEffect.NavigateToEdit -> {
                    navController.navigate("edit_customer/${effect.code}")
                }
                is ListCustomerEffect.NavigateToDelete -> {
                    navController.navigate("delete_customer/${effect.code}")
                }
            }
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate("create_customer")
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        }
    ) { padding ->

        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.customers.isEmpty() -> {
                EmptyCustomersView()
            }

            else -> {
                ListCustomer(
                    customers = uiState.customers,
                    modifier = Modifier.padding(padding)
                )
            }
        }
    }
}