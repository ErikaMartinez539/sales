package edu.itvo.sales.presentation.product.edit

import dagger.hilt.android.lifecycle.HiltViewModel
import androidx.lifecycle.ViewModel
import javax.inject.Inject
import androidx.lifecycle.viewModelScope
import edu.itvo.sales.presentation.product.create.CreateProductUiState
import edu.itvo.sales.domain.repository.ProductRepository
import edu.itvo.sales.presentation.product.create.CreateProductUiEffect
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.update
import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.presentation.product.create.CreateProductUiEvent

@HiltViewModel
class EditProductViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CreateProductUiState())
    val state: StateFlow<CreateProductUiState> = _state

    private val _effect = Channel<CreateProductUiEffect>()
    val effect = _effect.receiveAsFlow()

    fun loadProduct(code: String) {

        viewModelScope.launch {

            val product = repository.findProductByCode(code)

            if (product != null) {
                _state.update {
                    it.copy(
                        code = product.code,
                        name = product.name,
                        description = product.description,
                        category = product.category,
                        price = product.price.toString(),
                        stock = product.stock.toString(),
                        taxable = product.taxable,
                        available = product.available
                    )
                }
            }
        }
    }

    fun updateProduct() {

        val current = state.value

        viewModelScope.launch {

            val product = Product(
                code = current.code,
                name = current.name,
                description = current.description,
                category = current.category,
                price = current.price.toDoubleOrNull() ?: 0.0,
                stock = current.stock.toIntOrNull() ?: 0,
                taxable = current.taxable,
                available = current.available
            )

            repository.saveProduct(product)

            _effect.send(CreateProductUiEffect.ShowSuccess("Producto actualizado"))
            _effect.send(CreateProductUiEffect.NavigateBack)
        }
    }

    fun onEvent(event: CreateProductUiEvent) {

        _state.update { current ->

            val newState = when (event) {

                is CreateProductUiEvent.CodeChanged ->
                    current.copy(code = event.value)

                is CreateProductUiEvent.DescriptionChanged ->
                    current.copy(description = event.value)

                is CreateProductUiEvent.CategoryChanged ->
                    current.copy(category = event.value)

                is CreateProductUiEvent.PriceChanged ->
                    current.copy(price = event.value)

                is CreateProductUiEvent.StockChanged ->
                    current.copy(stock = event.value)

                is CreateProductUiEvent.TaxableChanged ->
                    current.copy(taxable = event.value)

                is CreateProductUiEvent.NameChanged ->
                    current.copy(name = event.value)

                is CreateProductUiEvent.AvailableChanged ->
                    current.copy(available = event.value)

                CreateProductUiEvent.SaveClicked -> current

                else -> current
            }

            newState
        }
    }
}