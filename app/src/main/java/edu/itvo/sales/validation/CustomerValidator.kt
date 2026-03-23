package edu.itvo.sales.validation

import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.presentation.ValidationResult

class CustomerValidator {

    operator fun invoke(customer: Customer): ValidationResult =
        listOfNotNull(

            "Code requerido".takeIf { customer.code.isBlank() },

            "Nombre requerido".takeIf { customer.name.isBlank() },

            "Email requerido".takeIf { customer.email.isBlank() },

            "Email inválido".takeIf {
                customer.email.isNotBlank() && !customer.email.contains("@")
            },

            "Dirección requerida".takeIf { customer.address.isBlank() }

        ).firstOrNull()
            ?.let { ValidationResult.Error(it) }
            ?: ValidationResult.Success
}