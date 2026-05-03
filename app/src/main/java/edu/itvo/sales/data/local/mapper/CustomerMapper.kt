package edu.itvo.sales.data.local.mapper

import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.data.local.entity.CustomerEntity

fun Customer.toEntity() = CustomerEntity(
    id = id,
    name = name,
    email = email,
    phone = phone,
    address = address,
    isActive = isActive
)
fun CustomerEntity.toDomain() = Customer(
    id = id,
    name = name,
    email = email,
    phone = phone,
    address = address,
    isActive = isActive
)