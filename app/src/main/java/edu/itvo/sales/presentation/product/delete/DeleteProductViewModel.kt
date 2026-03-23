package edu.itvo.sales.presentation.product.delete

import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import androidx.lifecycle.ViewModel
import edu.itvo.sales.domain.usecase.product.DeleteProductUseCase
import kotlinx.coroutines.flow.receiveAsFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

@HiltViewModel
class DeleteProductViewModel @Inject constructor(
    private val deleteProductUseCase: DeleteProductUseCase
) : ViewModel() {

    private val _effect = Channel<DeleteProductEffect>()
    val effect = _effect.receiveAsFlow()

    fun deleteProduct(code: String) {

        viewModelScope.launch {

            try {

                deleteProductUseCase(code)

                _effect.send(DeleteProductEffect.ShowSuccess("Producto eliminado"))
                _effect.send(DeleteProductEffect.NavigateBack)

            } catch (e: Exception) {

                _effect.send(
                    DeleteProductEffect.ShowError(
                        e.message ?: "Error al eliminar"
                    )
                )
            }
        }
    }
}