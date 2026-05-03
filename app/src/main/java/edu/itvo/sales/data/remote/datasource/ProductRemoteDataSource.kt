package edu.itvo.sales.data.remote.datasource

import edu.itvo.sales.data.remote.api.ProductApiService
import edu.itvo.sales.data.remote.dto.ProductDto
import javax.inject.Inject

class ProductRemoteDataSource @Inject constructor(
    private val api: ProductApiService
) {

    suspend fun findProductByCode(code: String): ProductDto {
        return api.findProductByCode(code)
    }

    suspend fun saveProduct(product: ProductDto): ProductDto {
        return api.saveProduct(product).data
    }

    suspend fun getProducts(): List<ProductDto> {
        val response = api.getProducts().data
        return response
    }

    suspend fun deleteProduct(code: String): ProductDto {
        return api.deleteProduct(code).data
    }

    suspend fun updateProduct(code: String, product: ProductDto): ProductDto {
        return api.updateProduct(code, product).data
    }
}