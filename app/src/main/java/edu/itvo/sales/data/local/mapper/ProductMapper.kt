package edu.itvo.sales.data.local.mapper

import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.data.local.entity.ProductEntity

fun Product.toEntity(): ProductEntity {
    return ProductEntity(
        code = code,
        name = name,
        description = description,
        category = category,
        price = price,
        stock = stock,
        taxable = taxable
    )
}
fun ProductEntity.toDomain(): Product {
    return Product(
        code = code,
        name = name,
        description = description,
        category = category,
        price = price,
        stock = stock,
        taxable = taxable
    )
}