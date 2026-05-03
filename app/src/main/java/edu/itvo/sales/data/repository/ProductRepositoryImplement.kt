package edu.itvo.sales.data.repository

import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import edu.itvo.sales.data.local.mapper.toEntity
import edu.itvo.sales.data.local.mapper.toDomain
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first
import edu.itvo.sales.data.local.dao.ProductDao

class ProductRepositoryImplement @Inject constructor(
    private val productDao: ProductDao
) : ProductRepository {

    override suspend fun saveProduct(product: Product) {
        productDao.insert(product.toEntity())
    }

    override suspend fun findProductByCode(productCode: String): Product? {
        return productDao.getProducts()
            .first()
            .find { it.code == productCode }
            ?.toDomain()
    }

    override suspend fun delete(productCode: String) {
        productDao.deleteByCode(productCode)
    }

    override fun getAll(): Flow<List<Product>> {
        return productDao.getProducts().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun updateProduct(product: Product) {
        productDao.insert(product.toEntity())
    }
}
