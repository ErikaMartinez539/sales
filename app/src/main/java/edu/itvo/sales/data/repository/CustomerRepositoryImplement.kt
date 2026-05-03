package edu.itvo.sales.data.repository

import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.repository.CustomerRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import edu.itvo.sales.data.local.mapper.toEntity
import edu.itvo.sales.data.local.mapper.toDomain
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first
import edu.itvo.sales.data.local.dao.CustomerDao

class CustomerRepositoryImplement @Inject constructor(
    private val customerDao: CustomerDao
) : CustomerRepository {

    override suspend fun saveCustomer(customer: Customer) {
        customerDao.insert(customer.toEntity())
    }

    override suspend fun findCustomerById(id: String): Customer? {
        return customerDao.getCustomers()
            .first()
            .find { it.id == id }
            ?.toDomain()
    }

    override suspend fun deleteCustomer(id: String) {
        customerDao.deleteById(id)
    }

    override fun getAll(): Flow<List<Customer>> {
        return customerDao.getCustomers().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun updateCustomer(customer: Customer) {
        customerDao.insert(customer.toEntity())
    }
}
