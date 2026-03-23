package edu.itvo.sales.data.repository.local

import androidx.room.Dao
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import edu.itvo.sales.data.repository.local.entity.ProductEntity
import androidx.room.Insert
import androidx.room.Delete
import androidx.room.OnConflictStrategy

@Dao
interface ProductDao {

    @Query("SELECT * FROM products")
    fun getAll(): Flow<List<ProductEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: ProductEntity)

    @Query("DELETE FROM products WHERE code = :code")
    suspend fun delete(code: String)
}