package edu.itvo.sales.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.itvo.sales.data.local.dao.CustomerDao
import edu.itvo.sales.data.local.dao.ProductDao
import edu.itvo.sales.data.local.datasource.CustomerLocalDataSource
import edu.itvo.sales.data.local.datasource.ProductLocalDataSource
import edu.itvo.sales.data.remote.api.CustomerApiService
import edu.itvo.sales.data.remote.api.ProductApiService
import edu.itvo.sales.data.remote.datasource.CustomerRemoteDataSource
import edu.itvo.sales.data.remote.datasource.ProductRemoteDataSource
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataSourceModule {

    @Provides
    @Singleton
    fun provideCustomerLocalDataSource(
        dao: CustomerDao
    ): CustomerLocalDataSource {
        return CustomerLocalDataSource(dao)
    }

    @Provides
    @Singleton
    fun provideProductLocalDataSource(
        dao: ProductDao
    ): ProductLocalDataSource {
        return ProductLocalDataSource(dao)
    }

    @Provides
    @Singleton
    fun provideCustomerRemoteDataSource(
        api: CustomerApiService
    ): CustomerRemoteDataSource {
        return CustomerRemoteDataSource(api)
    }

    @Provides
    @Singleton
    fun provideProductRemoteDataSource(
        api: ProductApiService
    ): ProductRemoteDataSource {
        return ProductRemoteDataSource(api)
    }
}