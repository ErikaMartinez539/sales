package edu.itvo.sales.data.repository

import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.repository.CustomerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import edu.itvo.sales.data.repository.local.CustomerDao
import javax.inject.Inject
import edu.itvo.sales.data.repository.local.mapper.toEntity
import edu.itvo.sales.data.repository.local.mapper.toDomain
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first

class CustomerRepositoryImplement @Inject constructor(
    private val customerDao: CustomerDao
) : CustomerRepository {

    override suspend fun saveCustomer(customer: Customer) {
        customerDao.insert(customer.toEntity())
    }

    override suspend fun findCustomerByCode(code: String): Customer? {
        return customerDao.getAll()
            .first()
            .find { it.code == code }
            ?.toDomain()
    }

    override suspend fun deleteCustomer(code: String) {
        customerDao.deleteByCode(code)
    }

    override fun getAll(): Flow<List<Customer>> {
        return customerDao.getAll().map { list ->
            list.map { it.toDomain() }
        }
    }
}
