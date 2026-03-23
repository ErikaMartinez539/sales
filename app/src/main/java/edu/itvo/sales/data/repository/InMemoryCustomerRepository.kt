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

    override fun getId(item: Customer): String = item.code

    override suspend fun saveCustomer(customer: Customer) {
        super.save(customer)
    }

    override suspend fun findCustomerByCode(code: String): Customer? {
        return super.findById(code)
    }

    override suspend fun deleteCustomer(code: String) {
        super.deleteById(code)
    }

    override fun getAll(): Flow<List<Customer>> = state
}