package edu.itvo.sales.domain.usecase.product

import edu.itvo.sales.domain.repository.ProductRepository
import edu.itvo.sales.domain.model.Product
import javax.inject.Inject
import edu.itvo.sales.validation.ProductValidator
import edu.itvo.sales.presentation.ValidationResult

class CreateProductUseCase @Inject constructor(
    private val repository: ProductRepository,
    private val validator: ProductValidator
    ) {

    suspend operator fun invoke(product: Product) {

        when (val result = validator(product)) {

            is ValidationResult.Error -> {
                throw IllegalArgumentException(result.message)
            }

            ValidationResult.Success -> {

                val existing = repository.findProductByCode(product.code)

                require(existing == null) {
                    "Product with code ${product.code} already exists"
                }

                repository.saveProduct(product)
            }
        }
    }
}