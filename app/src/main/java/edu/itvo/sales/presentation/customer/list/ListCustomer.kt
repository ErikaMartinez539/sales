package edu.itvo.sales.presentation.customer.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.sales.domain.model.Customer
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ListCustomer(
    customers: List<Customer>,
    modifier: Modifier = Modifier,
    viewModel: ListCustomerViewModel = viewModel()
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            items = customers,
            key = { it.code }
        ) { customer ->
            CustomerItem(
                customer = customer,
                onEditClick = { code ->
                    viewModel.onEditClick(code)
                },
                onDeleteClick = { code ->
                    viewModel.onDeleteClick(code)
                }
            )
        }
    }
}