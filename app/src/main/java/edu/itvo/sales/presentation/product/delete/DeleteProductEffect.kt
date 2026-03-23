package edu.itvo.sales.presentation.product.delete

sealed interface DeleteProductEffect {

    data object NavigateBack : DeleteProductEffect

    data class ShowError(val message: String) : DeleteProductEffect

    data class ShowSuccess(val message: String) : DeleteProductEffect
}