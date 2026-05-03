package edu.itvo.sales.data.remote.mapper

import edu.itvo.sales.data.local.entity.CustomerEntity
import edu.itvo.sales.data.remote.dto.CustomerDto
import edu.itvo.sales.domain.model.Customer

object CustomerRemoteMapper {

    fun CustomerDto.toDomain(): Customer = Customer(
        id, name, email, phone, address, isActive
    )

    fun CustomerDto.toEntity(): CustomerEntity = CustomerEntity(
        id, name, email, phone, address, isActive
    )

    fun Customer.toDto(): CustomerDto = CustomerDto(
        id, name, email, phone, address, isActive
    )
}