package edu.itvo.sales.presentation.customer.delete

sealed interface DeleteCustomerEffect {

    data object NavigateBack : DeleteCustomerEffect

    data class ShowError(val message: String) : DeleteCustomerEffect

    data class ShowSuccess(val message: String) : DeleteCustomerEffect
}