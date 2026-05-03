package edu.itvo.sales.data.repository

import edu.itvo.sales.data.local.datasource.CustomerLocalDataSource
import edu.itvo.sales.data.local.mapper.toDomain
import edu.itvo.sales.data.local.mapper.toEntity
import edu.itvo.sales.data.remote.datasource.CustomerRemoteDataSource
import edu.itvo.sales.data.remote.mapper.CustomerRemoteMapper.toEntity
import edu.itvo.sales.data.remote.mapper.CustomerRemoteMapper.toDomain
import edu.itvo.sales.data.remote.mapper.CustomerRemoteMapper.toDto
import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.repository.CustomerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject
import android.util.Log

class CustomerRepositoryImpl @Inject constructor(
    private val remote: CustomerRemoteDataSource,
    private val local: CustomerLocalDataSource
) : CustomerRepository {

    override fun getAll(): Flow<List<Customer>> {
        return local.getCustomers()
            .map { entities ->
                entities.map { it.toDomain() }
            }
            .onEach {
                syncRemote()
            }
    }

    private suspend fun syncRemote() {
        try {
            val remoteCustomers = remote.getCustomers()
            local.saveCustomers(
                remoteCustomers.map { it.toEntity() }
            )
        } catch (e: Exception) {
        }
    }

    override suspend fun findCustomerById(id: String): Customer? {
        val localCustomer = local.findCustomerById(id)
        if (localCustomer != null) {
            return localCustomer.toDomain()
        }
        return try {
            val remoteCustomer = remote.findCustomerById(id)
            local.saveCustomer(
                remoteCustomer.toEntity()
            )
            remoteCustomer.toDomain()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun saveCustomer(customer: Customer) {
        try {
            remote.saveCustomer(customer.toDto())
            local.saveCustomer(customer.toEntity())
        } catch (e: Exception) {
            local.saveCustomer(customer.toEntity())
        }
    }

    override suspend fun deleteCustomer(id: String) {
        try {
            remote.deleteCustomer(id)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        local.deleteCustomer(id)
    }

    override suspend fun updateCustomer(customer: Customer) {
        try {
            remote.updateCustomer(customer.id, customer.toDto())
            local.saveCustomer(customer.toEntity())
        } catch (e: Exception) {
            local.saveCustomer(customer.toEntity())
        }
    }
}