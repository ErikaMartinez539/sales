package edu.itvo.sales.domain.repository
import edu.itvo.sales.domain.model.Customer
import kotlinx.coroutines.flow.Flow
interface CustomerRepository {
    suspend fun saveCustomer(customer: Customer)
    suspend fun findCustomerById(id: String): Customer?
    suspend fun deleteCustomer(id: String)
    suspend fun updateCustomer(customer: Customer)
    fun getAll(): Flow<List<Customer>>
}