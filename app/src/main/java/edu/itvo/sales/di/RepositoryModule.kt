package edu.itvo.sales.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.itvo.sales.data.repository.InMemoryProductRepository
import edu.itvo.sales.domain.repository.ProductRepository
import edu.itvo.sales.data.repository.InMemoryCustomerRepository
import edu.itvo.sales.domain.repository.CustomerRepository
import edu.itvo.sales.data.repository.CustomerRepositoryImplement
import edu.itvo.sales.data.remote.FirestoreCustomerRepository
import javax.inject.Singleton
import edu.itvo.sales.data.remote.FirestoreProductRepository
import edu.itvo.sales.data.repository.CustomerRepositoryImpl
import edu.itvo.sales.data.repository.ProductRepositoryImpl
import edu.itvo.sales.data.repository.ProductRepositoryImplement

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        //repository: FirestoreProductRepository
        //repository: ProductRepositoryImplement
        repositoryImpl: ProductRepositoryImpl
        //repository: InMemoryProductRepository
    ): ProductRepository

    @Binds
    @Singleton
    abstract fun bindCustomerRepository(
        //repository: InMemoryCustomerRepository
        //repository: CustomerRepositoryImplement
        //repository: FirestoreCustomerRepository
        repositoryImpl: CustomerRepositoryImpl
    ): CustomerRepository
}