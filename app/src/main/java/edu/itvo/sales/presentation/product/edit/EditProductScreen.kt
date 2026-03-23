package edu.itvo.sales.presentation.product.edit

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import edu.itvo.sales.presentation.product.create.CreateProductUiEffect
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import androidx.compose.material3.OutlinedTextField
import edu.itvo.sales.presentation.product.create.CreateProductUiEvent
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.Alignment
import androidx.compose.material3.Switch
import androidx.compose.foundation.layout.width

@Composable
fun EditProductScreen(
    productCode: String,
    onNavigateBack: () -> Unit,
    viewModel: EditProductViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.loadProduct(productCode)

        viewModel.effect.collect { effect ->
            when (effect) {
                CreateProductUiEffect.NavigateBack -> onNavigateBack()

                is CreateProductUiEffect.ShowError ->
                    snackbarHostState.showSnackbar(effect.message)

                is CreateProductUiEffect.ShowSuccess ->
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
                value = state.code,
                onValueChange = {},
                label = { Text("Code") },
                readOnly = true
            )

            OutlinedTextField(
                value = state.name,
                onValueChange = {
                    viewModel.onEvent(
                        CreateProductUiEvent.NameChanged(it)
                    )
                },
                label = { Text("Nombre") }
            )

            OutlinedTextField(
                value = state.description,
                onValueChange = {
                    viewModel.onEvent(
                        CreateProductUiEvent.DescriptionChanged(it)
                    )
                },
                label = { Text("Descripción") }
            )

            OutlinedTextField(
                value = state.category,
                onValueChange = {
                    viewModel.onEvent(
                        CreateProductUiEvent.CategoryChanged(it)
                    )
                },
                label = { Text("Categoría") }
            )

            OutlinedTextField(
                value = state.price,
                onValueChange = {
                    viewModel.onEvent(
                        CreateProductUiEvent.PriceChanged(it)
                    )
                },
                label = { Text("Precio") }
            )

            OutlinedTextField(
                value = state.stock,
                onValueChange = {
                    viewModel.onEvent(
                        CreateProductUiEvent.StockChanged(it)
                    )
                },
                label = { Text("Stock") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Disponible")

            Row(verticalAlignment = Alignment.CenterVertically) {

                Switch(
                    checked = state.available,
                    onCheckedChange = {
                        viewModel.onEvent(
                            CreateProductUiEvent.AvailableChanged(it)
                        )
                    }
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(if (state.available) "Sí" else "No")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    viewModel.updateProduct()
                }
            ) {
                Text("Actualizar")
            }
        }
    }
}