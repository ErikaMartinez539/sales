package edu.itvo.sales.presentation.customer.create

interface CreateCustomerUiEvent {

    data class CodeChanged(val value: String) : CreateCustomerUiEvent

    data class NameChanged(val value: String) : CreateCustomerUiEvent

    data class EmailChanged(val value: String) : CreateCustomerUiEvent

    data class PhoneChanged(val value: String) : CreateCustomerUiEvent

    data class AddressChanged(val value: String) : CreateCustomerUiEvent

    data class IsActiveChanged(val value: Boolean) : CreateCustomerUiEvent

    object SaveClicked : CreateCustomerUiEvent
}