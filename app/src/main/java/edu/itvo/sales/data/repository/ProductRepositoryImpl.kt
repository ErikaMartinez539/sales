package edu.itvo.sales.data.repository

import edu.itvo.sales.data.local.datasource.ProductLocalDataSource
import edu.itvo.sales.data.local.mapper.toEntity
import edu.itvo.sales.data.local.mapper.toDomain
import edu.itvo.sales.data.remote.datasource.ProductRemoteDataSource
import edu.itvo.sales.data.remote.mapper.ProductRemoteMapper.toDto
import edu.itvo.sales.data.remote.mapper.ProductRemoteMapper.toEntity
import edu.itvo.sales.data.remote.mapper.ProductRemoteMapper.toDomain
import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import android.util.Log
import edu.itvo.sales.data.remote.mapper.CustomerRemoteMapper.toDto
import edu.itvo.sales.domain.model.Customer

class ProductRepositoryImpl @Inject constructor(
    private val remote: ProductRemoteDataSource,
    private val local: ProductLocalDataSource
) : ProductRepository {

    override fun getAll(): Flow<List<Product>> = flow {
        try {
            val remoteProducts = remote.getProducts()
            local.saveProducts(
                remoteProducts.map { it.toEntity() }
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
        emitAll(
            local.getProducts().map { list ->
                list.map { it.toDomain() }
            }
        )
    }

    override suspend fun findProductByCode(productCode: String): Product? {
        val localProduct = local.findProductByCode(productCode)
        if (localProduct != null) {
            return localProduct.toDomain()
        }
        return try {
            val remoteProduct = remote.findProductByCode(productCode)
            local.saveProduct(
                remoteProduct.toEntity()
            )
            remoteProduct.toDomain()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun saveProduct(product: Product) {
        try {
            remote.saveProduct(product.toDto())
            local.saveProduct(product.toEntity())
        } catch (e: Exception) {
            local.saveProduct(product.toEntity())
        }
    }

    override suspend fun delete(productCode: String) {
        try {
            remote.deleteProduct(productCode)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        local.deleteProduct(productCode)
    }

    override suspend fun updateProduct(product: Product) {
        try {
            remote.updateProduct(product.code, product.toDto())
            local.saveProduct(product.toEntity())
        } catch (e: Exception) {
            local.saveProduct(product.toEntity())
        }
    }
}
