package edu.itvo.sales.presentation.customer.create

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun CreateCustomerScreen(
    viewModel: CreateCustomerViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {

    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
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
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedTextField(
                value = state.code,
                onValueChange = {
                    viewModel.onEvent(CreateCustomerUiEvent.CodeChanged(it))
                },
                label = { Text("Code") }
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

            Column {

                Text("Activo")

                Row(verticalAlignment = Alignment.CenterVertically) {

                    Switch(
                        checked = state.isActive,
                        onCheckedChange = {
                            viewModel.onEvent(
                                CreateCustomerUiEvent.IsActiveChanged(it)
                            )
                        }
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(if (state.isActive) "Sí" else "No")
                }
            }

            Button(
                onClick = {
                    viewModel.onEvent(CreateCustomerUiEvent.SaveClicked)
                }
            ) {
                Text("Guardar")
            }
        }
    }
}