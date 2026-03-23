package edu.itvo.sales.presentation.customer.edit

import dagger.hilt.android.lifecycle.HiltViewModel
import androidx.lifecycle.ViewModel
import javax.inject.Inject
import androidx.lifecycle.viewModelScope
import edu.itvo.sales.presentation.customer.create.CreateCustomerUiState
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.update
import edu.itvo.sales.domain.repository.CustomerRepository
import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.presentation.customer.create.CreateCustomerUiEffect
import edu.itvo.sales.presentation.customer.create.CreateCustomerUiEvent

@HiltViewModel
class EditCustomerViewModel @Inject constructor(
    private val repository: CustomerRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CreateCustomerUiState())
    val state: StateFlow<CreateCustomerUiState> = _state

    private val _effect = Channel<CreateCustomerUiEffect>()
    val effect = _effect.receiveAsFlow()

    fun loadCustomer(code: String) {
        viewModelScope.launch {

            val customer = repository.findCustomerByCode(code)

            if (customer != null) {
                _state.update {
                    it.copy(
                        code = customer.code,
                        name = customer.name,
                        email = customer.email,
                        address = customer.address
                    )
                }
            }
        }
    }

    fun updateCustomer() {
        val current = state.value

        viewModelScope.launch {

            val customer = Customer(
                code = current.code,
                name = current.name,
                email = current.email,
                address = current.address
            )

            repository.saveCustomer(customer)

            _effect.send(CreateCustomerUiEffect.ShowSuccess("Cliente actualizado"))
            _effect.send(CreateCustomerUiEffect.NavigateBack)
        }
    }

    fun onEvent(event: CreateCustomerUiEvent) {
        _state.update { current ->

            when (event) {
                is CreateCustomerUiEvent.NameChanged ->
                    current.copy(name = event.value)

                is CreateCustomerUiEvent.EmailChanged ->
                    current.copy(email = event.value)

                is CreateCustomerUiEvent.AddressChanged ->
                    current.copy(address = event.value)

                else -> current
            }
        }
    }
}