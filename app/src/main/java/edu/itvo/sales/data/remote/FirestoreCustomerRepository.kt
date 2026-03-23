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

    override suspend fun findCustomerByCode(code: String): Customer? {
        return firebaseDataSource.findCustomerByCode(code)
    }

    override suspend fun saveCustomer(customer: Customer) {
        firebaseDataSource.saveCustomer(customer)
    }

    override suspend fun deleteCustomer(code: String) {
        firebaseDataSource.deleteCustomer(code)
    }
}
