package edu.itvo.sales.presentation.customer.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.usecase.customer.ListCustomersUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListCustomerViewModel @Inject constructor(
    getCustomersUseCase: ListCustomersUseCase
) : ViewModel() {

    private val _effect = Channel<ListCustomerEffect>()
    val effect = _effect.receiveAsFlow()

    val uiState: StateFlow<ListCustomerUiState> =
        getCustomersUseCase()
            .map { customers ->
                ListCustomerUiState(
                    isLoading = false,
                    customers = customers
                )
            }
            .onStart {
                emit(ListCustomerUiState(isLoading = true))
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                ListCustomerUiState()
            )

    fun onEditClick(code: String) {
        viewModelScope.launch {
            _effect.send(ListCustomerEffect.NavigateToEdit(code))
        }
    }

    fun onDeleteClick(code: String) {
        viewModelScope.launch {
            _effect.send(ListCustomerEffect.NavigateToDelete(code))
        }
    }
}

data class ListCustomerUiState(
    val isLoading: Boolean = false,
    val customers: List<Customer> = emptyList()
)