package edu.itvo.sales.data.remote

import com.google.firebase.firestore.FirebaseFirestore
import edu.itvo.sales.domain.model.Customer
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class CustomerFirebaseDataSource @Inject constructor() {

    private val firestore = FirebaseFirestore.getInstance()
    private val collection = firestore.collection("customers")

    fun getCustomers(): Flow<List<Customer>> = callbackFlow {

        val listener = collection.addSnapshotListener { snapshot, error ->

            if (error != null) {
                close(error)
                return@addSnapshotListener
            }

            val customers = snapshot?.documents?.mapNotNull {
                it.toObject(Customer::class.java)
            } ?: emptyList()

            trySend(customers)
        }

        awaitClose { listener.remove() }
    }

    suspend fun findCustomerById(id: String): Customer? {
        val doc = collection.document(id).get().await()
        return doc.toObject(Customer::class.java)
    }

    suspend fun saveCustomer(customer: Customer) {
        collection.document(customer.id).set(customer).await()
    }

    suspend fun deleteCustomer(id: String) {
        collection.document(id).delete().await()
    }
}