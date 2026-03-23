package edu.itvo.sales.presentation.product.create

import androidx.lifecycle.ViewModel
import edu.itvo.sales.domain.usecase.product.CreateProductUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.channels.Channel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import edu.itvo.sales.domain.model.Product

@HiltViewModel
class CreateProductViewModel @Inject constructor(
    private val createProductUseCase: CreateProductUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CreateProductUiState())
    val state: StateFlow<CreateProductUiState> = _state

    private val _effect = Channel<CreateProductUiEffect>()
    val effect = _effect.receiveAsFlow()

    private fun updateState(update: CreateProductUiState.() -> CreateProductUiState) {
        _state.update(update)
    }

    fun onEvent(event: CreateProductUiEvent) {

        when (event) {

            is CreateProductUiEvent.CodeChanged ->
                updateState { copy(code = event.value) }

            is CreateProductUiEvent.NameChanged ->
                updateState { copy(name = event.value) }

            is CreateProductUiEvent.DescriptionChanged ->
                updateState { copy(description = event.value) }

            is CreateProductUiEvent.CategoryChanged ->
                updateState { copy(category = event.value) }

            is CreateProductUiEvent.PriceChanged ->
                updateState { copy(price = event.value) }

            is CreateProductUiEvent.StockChanged ->
                updateState { copy(stock = event.value) }

            is CreateProductUiEvent.TaxableChanged ->
                updateState { copy(taxable = event.value) }

            is CreateProductUiEvent.AvailableChanged ->
                updateState { copy(available = event.value) }

            CreateProductUiEvent.SaveClicked ->
                saveProduct()
        }
    }


    private fun saveProduct() {

        val currentState = state.value

        if (currentState.code.isBlank()) {
            sendEffect(CreateProductUiEffect.ShowError("Code required"))
            return
        }


        viewModelScope.launch {

            updateState { copy(isLoading = true) }

            try {

                val price = currentState.price.toDoubleOrNull() ?: 0.0
                val stock = currentState.stock.toIntOrNull() ?: 0

                val product = Product(
                    code = currentState.code,
                    name = currentState.name,
                    description = currentState.description,
                    category = currentState.category,
                    price = price,
                    stock = stock,
                    taxable = currentState.taxable,
                    available = currentState.available
                )

                createProductUseCase(product)

                sendEffect(CreateProductUiEffect.ShowSuccess("Product created"))
                sendEffect(CreateProductUiEffect.NavigateBack)

            } catch (e: Exception) {

                sendEffect(
                    CreateProductUiEffect.ShowError(
                        e.message ?: "Unknown error"
                    )
                )

            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }

    private fun sendEffect(effect: CreateProductUiEffect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }
}