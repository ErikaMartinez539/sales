package edu.itvo.sales.data.remote.datasource

import edu.itvo.sales.data.remote.api.CustomerApiService
import edu.itvo.sales.data.remote.dto.CustomerDto
import javax.inject.Inject
import android.util.Log

class CustomerRemoteDataSource @Inject constructor(
    private val api: CustomerApiService
) {

    suspend fun getCustomers(): List<CustomerDto> {
        val response = api.getCustomers()
        return response.data
    }

    suspend fun findCustomerById(id: String): CustomerDto {
        return api.findCustomerById(id).data
    }

    suspend fun saveCustomer(customer: CustomerDto): CustomerDto {
        return api.saveCustomer(customer).data
    }

    suspend fun deleteCustomer(id: String): CustomerDto {
        return api.deleteCustomer(id).data
    }

    suspend fun updateCustomer(id: String, customer: CustomerDto): CustomerDto {
        return api.updateCustomer(id, customer).data
    }
}