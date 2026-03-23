package edu.itvo.sales.di

import android.content.Context
import androidx.room.Room
import edu.itvo.sales.data.repository.local.AppDatabase
import edu.itvo.sales.data.repository.local.ProductDao
import edu.itvo.sales.data.repository.local.CustomerDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {

        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "sales_database"
        ).fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideProductDao(
        database: AppDatabase
    ): ProductDao {

        return database.productDao()
    }

    @Provides
    fun provideCustomerDao(
        database: AppDatabase
    ): CustomerDao {
        return database.customerDao()
    }
}