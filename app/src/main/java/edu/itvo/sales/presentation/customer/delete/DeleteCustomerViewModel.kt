package edu.itvo.sales.presentation.customer.delete

import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import androidx.lifecycle.ViewModel
import edu.itvo.sales.domain.usecase.customer.DeleteCustomerUseCase
import kotlinx.coroutines.flow.receiveAsFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

@HiltViewModel
class DeleteCustomerViewModel @Inject constructor(
    private val deleteCustomerUseCase: DeleteCustomerUseCase
) : ViewModel() {

    private val _effect = Channel<DeleteCustomerEffect>()
    val effect = _effect.receiveAsFlow()

    fun deleteCustomer(code: String) {

        viewModelScope.launch {

            try {

                deleteCustomerUseCase(code)

                _effect.send(DeleteCustomerEffect.ShowSuccess("Cliente eliminado"))
                _effect.send(DeleteCustomerEffect.NavigateBack)

            } catch (e: Exception) {

                _effect.send(
                    DeleteCustomerEffect.ShowError(
                        e.message ?: "Error al eliminar"
                    )
                )
            }
        }
    }
}
