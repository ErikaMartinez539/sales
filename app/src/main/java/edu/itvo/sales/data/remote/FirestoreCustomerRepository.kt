package edu.itvo.sales.data.remote

import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.repository.CustomerRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FirestoreCustomerRepository @Inject constructor(
    private val firebaseDataSource: CustomerFirebaseDataSource
) : CustomerRepository {

    override fun getAll(): Flow<List<Customer>> {
        return firebaseDataSource.getCustomers()
    }

    override suspend fun findCustomerById(id: String): Customer? {
        return firebaseDataSource.findCustomerById(id)
    }

    override suspend fun saveCustomer(customer: Customer) {
        firebaseDataSource.saveCustomer(customer)
    }

    override suspend fun deleteCustomer(id: String) {
        firebaseDataSource.deleteCustomer(id)
    }

    override suspend fun updateCustomer(customer: Customer) {
        firebaseDataSource.saveCustomer(customer)
    }
}
