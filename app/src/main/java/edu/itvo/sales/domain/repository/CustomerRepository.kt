package edu.itvo.sales.domain.repository

import edu.itvo.sales.domain.model.Customer
import kotlinx.coroutines.flow.Flow

interface CustomerRepository {

    suspend fun saveCustomer(customer: Customer)
    suspend fun findCustomerByCode(code: String): Customer?
    suspend fun deleteCustomer(code: String)
    fun getAll(): Flow<List<Customer>>
}