package edu.itvo.sales.domain.usecase.product

import javax.inject.Inject
import edu.itvo.sales.domain.repository.ProductRepository
import edu.itvo.sales.domain.model.Product

class UpdateProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(product: Product) {
        repository.saveProduct(product)
    }
}