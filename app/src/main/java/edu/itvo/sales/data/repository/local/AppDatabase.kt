package edu.itvo.sales.data.repository.local

import androidx.room.Database
import edu.itvo.sales.data.repository.local.entity.ProductEntity
import androidx.room.RoomDatabase
import edu.itvo.sales.data.repository.local.entity.CustomerEntity

@Database(
    entities = [ProductEntity::class,
        CustomerEntity::class],
    version = 2,
    
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao
    abstract fun customerDao(): CustomerDao
}