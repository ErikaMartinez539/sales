package edu.itvo.sales.data.repository

import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryProductRepository @Inject constructor()
    : BaseInMemoryRepository<Product, String>(
    initialData = listOf(
        Product("P1", "Laptop", "Electronics", "Electronics", 15000.0, 10, true),
        Product("P2", "Mouse", "Electronics", "Electronics", 500.0, 50, true),
        Product("P3", "Desk", "Furniture", "Furniture", 3000.0, 5, false)
    )
), ProductRepository {

    override fun getId(item: Product): String = item.code

    override suspend fun saveProduct(product: Product) {
        super.save(product)
    }

    override suspend fun findProductByCode(productCode: String): Product? {
        return super.findById(productCode)
    }

    override suspend fun delete(productCode: String) {
        state.value = state.value.filter { it.code != productCode }
    }

    override fun getAll(): Flow<List<Product>> {
        return state
    }

    override suspend fun updateProduct(product: Product) {
        super.save(product)
    }
}