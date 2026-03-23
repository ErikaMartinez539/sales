package edu.itvo.sales.data.repository.local

import androidx.room.Dao
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import edu.itvo.sales.data.repository.local.entity.CustomerEntity
import androidx.room.Insert
import androidx.room.Delete
import androidx.room.OnConflictStrategy

@Dao
interface CustomerDao {

    @Query("SELECT * FROM customers")
    fun getAll(): Flow<List<CustomerEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(customer: CustomerEntity)

    @Query("DELETE FROM customers WHERE code = :code")
    suspend fun deleteByCode(code: String)
}