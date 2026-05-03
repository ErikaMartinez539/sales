package edu.itvo.sales.data.remote

import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FirestoreProductRepository @Inject constructor(
    private val firebaseDataSource: ProductFirebaseDataSource
) : ProductRepository {

    override fun getAll(): Flow<List<Product>> {
        return firebaseDataSource.getProducts()
    }

    override suspend fun findProductByCode(productCode: String): Product? {
        return firebaseDataSource.findProductByCode(productCode)
    }

    override suspend fun saveProduct(product: Product) {
        firebaseDataSource.saveProduct(product)
    }

    override suspend fun delete(productCode: String) {
        firebaseDataSource.deleteProduct(productCode)
    }

    override suspend fun updateProduct(product: Product) {
        firebaseDataSource.saveProduct(product)
    }
}