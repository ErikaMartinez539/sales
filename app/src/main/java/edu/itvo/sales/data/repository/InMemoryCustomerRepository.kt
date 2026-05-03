package edu.itvo.sales.data.repository

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton
import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.repository.CustomerRepository

@Singleton
class InMemoryCustomerRepository @Inject constructor()
    : BaseInMemoryRepository<Customer, String>(
    initialData = listOf()
), CustomerRepository {

    override fun getId(item: Customer): String = item.id

    override suspend fun saveCustomer(customer: Customer) {
        super.save(customer)
    }

    override suspend fun findCustomerById(id: String): Customer? {
        return super.findById(id)
    }

    override suspend fun deleteCustomer(id: String) {
        super.deleteById(id)
    }

    override fun getAll(): Flow<List<Customer>> = state

    override suspend fun updateCustomer(customer: Customer) {
        super.save(customer)
    }
}