package edu.itvo.sales.data.repository

import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import edu.itvo.sales.data.repository.local.ProductDao
import javax.inject.Inject
import edu.itvo.sales.data.repository.local.mapper.toEntity
import edu.itvo.sales.data.repository.local.mapper.toDomain
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first

class ProductRepositoryImplement @Inject constructor(
    private val productDao: ProductDao
) : ProductRepository {

    override suspend fun saveProduct(product: Product) {
        productDao.insert(product.toEntity())
    }

    override suspend fun findProductByCode(productCode: String): Product? {
        return productDao.getAll()
            .first()
            .find { it.code == productCode }
            ?.toDomain()
    }

    override suspend fun delete(productCode: String) {
        productDao.delete(productCode)
    }

    override fun getAll(): Flow<List<Product>> {
        return productDao.getAll().map { list ->
            list.map { it.toDomain() }
        }
    }
}
