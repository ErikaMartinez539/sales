package edu.itvo.sales.data.repository.local.mapper

import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.data.repository.local.entity.CustomerEntity

fun Customer.toEntity() = CustomerEntity(
    code = code,
    name = name,
    email = email,
    phone = phone,
    address = address,
    isActive = isActive
)

fun CustomerEntity.toDomain() = Customer(
    code = code,
    name = name,
    email = email,
    phone = phone,
    address = address,
    isActive = isActive
)