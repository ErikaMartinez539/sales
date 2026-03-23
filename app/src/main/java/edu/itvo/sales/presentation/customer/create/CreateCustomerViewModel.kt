package edu.itvo.sales.presentation.customer.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.usecase.customer.CreateCustomerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateCustomerViewModel @Inject constructor(
    private val createCustomerUseCase: CreateCustomerUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CreateCustomerUiState())
    val state: StateFlow<CreateCustomerUiState> = _state

    private val _effect = Channel<CreateCustomerUiEffect>()
    val effect = _effect.receiveAsFlow()

    private fun updateState(update: CreateCustomerUiState.() -> CreateCustomerUiState) {
        _state.update(update)
    }

    fun onEvent(event: CreateCustomerUiEvent) {

        when (event) {

            is CreateCustomerUiEvent.CodeChanged ->
                updateState { copy(code = event.value) }

            is CreateCustomerUiEvent.NameChanged ->
                updateState { copy(name = event.value) }

            is CreateCustomerUiEvent.EmailChanged ->
                updateState { copy(email = event.value) }

            is CreateCustomerUiEvent.PhoneChanged ->
                updateState { copy(phone = event.value) }

            is CreateCustomerUiEvent.AddressChanged ->
                updateState { copy(address = event.value) }

            is CreateCustomerUiEvent.IsActiveChanged ->
                updateState { copy(isActive = event.value) }

            CreateCustomerUiEvent.SaveClicked ->
                saveCustomer()
        }
    }

    private fun saveCustomer() {

        val currentState = state.value

        if (currentState.code.isBlank()) {
            sendEffect(CreateCustomerUiEffect.ShowError("Code required"))
            return
        }

        viewModelScope.launch {

            updateState { copy(isLoading = true) }

            try {

                val customer = Customer(
                    code = currentState.code,
                    name = currentState.name,
                    email = currentState.email,
                    phone = currentState.phone,
                    address = currentState.address,
                    isActive = currentState.isActive
                )

                createCustomerUseCase(customer)

                sendEffect(CreateCustomerUiEffect.ShowSuccess("Customer created"))
                sendEffect(CreateCustomerUiEffect.NavigateBack)

            } catch (e: Exception) {

                sendEffect(
                    CreateCustomerUiEffect.ShowError(
                        e.message ?: "Unknown error"
                    )
                )

            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }

    private fun sendEffect(effect: CreateCustomerUiEffect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }
}