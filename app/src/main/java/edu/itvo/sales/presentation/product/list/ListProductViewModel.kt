package edu.itvo.sales.presentation.product.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.domain.usecase.product.ListProductsUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch


@HiltViewModel
class ListProductViewModel @Inject constructor(
    getProductsUseCase: ListProductsUseCase
) : ViewModel() {

    private val _effect = Channel<ListProductEffect>()
    val effect = _effect.receiveAsFlow()

    val uiState: StateFlow<ListProductUiState> =
        getProductsUseCase()
            .map { products ->
                ListProductUiState(
                    isLoading = false,
                    products = products
                )
            }
            .onStart {
                emit(ListProductUiState(isLoading = true))
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                ListProductUiState()
            )

    fun onEditClick(code: String) {

        viewModelScope.launch {
            _effect.send(
                ListProductEffect.NavigateToEdit(code)
            )
        }

    }

    fun onDeleteClick(code: String) {

        viewModelScope.launch {
            _effect.send(
                ListProductEffect.NavigateToDelete(code)
            )
        }

    }
}

data class ListProductUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList()
)