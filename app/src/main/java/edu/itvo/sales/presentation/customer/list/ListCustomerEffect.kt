package edu.itvo.sales.presentation.customer.list

sealed interface ListCustomerEffect {

    data class NavigateToEdit(val code: String) : ListCustomerEffect

    data class NavigateToDelete(val code: String) : ListCustomerEffect
}