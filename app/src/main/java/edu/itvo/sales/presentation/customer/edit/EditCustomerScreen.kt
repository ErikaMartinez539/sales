package edu.itvo.sales.presentation.customer.edit

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import edu.itvo.sales.presentation.customer.create.CreateCustomerUiEvent
import edu.itvo.sales.presentation.customer.create.CreateCustomerUiEffect

@Composable
fun EditCustomerScreen(
    customerCode: String,
    onNavigateBack: () -> Unit,
    viewModel: EditCustomerViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.loadCustomer(customerCode)

        viewModel.effect.collect { effect ->
            when (effect) {

                CreateCustomerUiEffect.NavigateBack -> onNavigateBack()

                is CreateCustomerUiEffect.ShowError ->
                    snackbarHostState.showSnackbar(effect.message)

                is CreateCustomerUiEffect.ShowSuccess ->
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

            OutlinedTextField(
                value = state.id,
                onValueChange = {},
                label = { Text("Id") },
                readOnly = true
            )

            OutlinedTextField(
                value = state.name,
                onValueChange = {
                    viewModel.onEvent(CreateCustomerUiEvent.NameChanged(it))
                },
                label = { Text("Nombre") }
            )

            OutlinedTextField(
                value = state.email,
                onValueChange = {
                    viewModel.onEvent(CreateCustomerUiEvent.EmailChanged(it))
                },
                label = { Text("Email") }
            )

            OutlinedTextField(
                value = state.phone,
                onValueChange = {
                    viewModel.onEvent(CreateCustomerUiEvent.PhoneChanged(it))
                },
                label = { Text("Teléfono") }
            )

            OutlinedTextField(
                value = state.address,
                onValueChange = {
                    viewModel.onEvent(CreateCustomerUiEvent.AddressChanged(it))
                },
                label = { Text("Dirección") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    viewModel.updateCustomer()
                }
            ) {
                Text("Actualizar")
            }
        }
    }
}