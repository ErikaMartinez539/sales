package edu.itvo.sales.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.itvo.sales.validation.ProductValidator
import edu.itvo.sales.validation.CustomerValidator

@Module
@InstallIn(SingletonComponent::class)
object ValidatorModule {

    @Provides
    fun provideProductValidator(): ProductValidator {
        return ProductValidator()
    }

    @Provides
    fun provideCustomerValidator(): CustomerValidator {
        return CustomerValidator()
    }
}