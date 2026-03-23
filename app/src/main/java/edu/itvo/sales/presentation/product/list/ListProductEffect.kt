package edu.itvo.sales.presentation.product.list

sealed interface ListProductEffect {

    data class NavigateToEdit(
        val code: String
    ) : ListProductEffect

    data class NavigateToDelete(
        val code: String
    ) : ListProductEffect
}