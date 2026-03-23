package edu.itvo.sales.domain.usecase.product

import javax.inject.Inject
import edu.itvo.sales.domain.repository.ProductRepository

class DeleteProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(code: String) {
        repository.delete(code)
    }
}