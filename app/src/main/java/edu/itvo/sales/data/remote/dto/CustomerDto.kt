package edu.itvo.sales.data.remote.dto

data class CustomerDto (
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val address: String,
    val isActive: Boolean
)