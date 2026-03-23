package edu.itvo.sales.data.repository.local.mapper

import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.data.repository.local.entity.ProductEntity

// Product -> Entity
fun Product.toEntity(): ProductEntity {
    return ProductEntity(
        code = code,
        name = name,
        description = description,
        category = category,
        price = price,
        stock = stock,
        taxable = taxable,
        available = available
    )
}

// Entity -> Product
fun ProductEntity.toDomain(): Product {
    return Product(
        code = code,
        name = name,
        description = description,
        category = category,
        price = price,
        stock = stock,
        taxable = taxable,
        available = available
    )
}