package edu.itvo.sales.data.repository.local

import androidx.room.Database
import edu.itvo.sales.data.local.entity.ProductEntity
import androidx.room.RoomDatabase
import edu.itvo.sales.data.local.entity.CustomerEntity
import edu.itvo.sales.data.local.dao.CustomerDao
import edu.itvo.sales.data.local.dao.ProductDao

@Database(
    entities = [ProductEntity::class,
        CustomerEntity::class],
    version = 3,
    
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun customerDao(): CustomerDao
}