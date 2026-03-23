package edu.itvo.sales.presentation.customer.delete

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.remember
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.width

@Composable
fun DeleteCustomerScreen(
    customerCode: String,
    onNavigateBack: () -> Unit,
    viewModel: DeleteCustomerViewModel = hiltViewModel()
) {

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->

            when (effect) {
                DeleteCustomerEffect.NavigateBack -> onNavigateBack()

                is DeleteCustomerEffect.ShowError ->
                    snackbarHostState.showSnackbar(effect.message)

                is DeleteCustomerEffect.ShowSuccess ->
                    snackbarHostState.showSnackbar(effect.message)
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Text("¿Eliminar cliente con código: $customerCode?")

            Spacer(modifier = Modifier.height(16.dp))

            Row {

                Button(
                    onClick = {
                        viewModel.deleteCustomer(customerCode)
                    }
                ) {
                    Text("Eliminar")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = onNavigateBack
                ) {
                    Text("Cancelar")
                }
            }
        }
    }
}