package edu.itvo.sales.domain.usecase.customer

import edu.itvo.sales.domain.repository.CustomerRepository
import edu.itvo.sales.domain.model.Customer
import javax.inject.Inject
import edu.itvo.sales.validation.CustomerValidator
import edu.itvo.sales.presentation.ValidationResult

class CreateCustomerUseCase @Inject constructor(
    private val repository: CustomerRepository,
    private val validator: CustomerValidator
) {

    suspend operator fun invoke(customer: Customer) {

        when (val result = validator(customer)) {

            is ValidationResult.Error -> {
                throw IllegalArgumentException(result.message)
            }

            ValidationResult.Success -> {

                val existing = repository.findCustomerByCode(customer.code)

                require(existing == null) {
                    "Customer with code ${customer.code} already exists"
                }

                repository.saveCustomer(customer)
            }
        }
    }
}