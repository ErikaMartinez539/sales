package edu.itvo.sales.domain.repository
import edu.itvo.sales.domain.model.Product
import kotlinx.coroutines.flow.Flow
interface ProductRepository {
    suspend fun saveProduct(product: Product)
    suspend fun findProductByCode(productCode: String): Product?
    suspend fun delete(productCode: String)
    suspend fun updateProduct(product: Product)
    fun getAll(): Flow<List<Product>>
}