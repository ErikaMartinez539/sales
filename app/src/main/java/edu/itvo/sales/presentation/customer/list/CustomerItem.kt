package edu.itvo.sales.presentation.customer.list

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.sales.domain.model.Customer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Delete

@Composable
fun CustomerItem(
    customer: Customer,
    onEditClick: (String) -> Unit,
    onDeleteClick: (String) -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = customer.name,
                    style = MaterialTheme.typography.titleMedium
                )

                Row {
                    IconButton(onClick = { onEditClick(customer.code) }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit")
                    }

                    IconButton(onClick = { onDeleteClick(customer.code) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text("Code: ${customer.code}")

            Spacer(modifier = Modifier.height(4.dp))

            Text("Email: ${customer.email}")

            Spacer(modifier = Modifier.height(4.dp))

            Text("Tel: ${customer.phone}")

            Spacer(modifier = Modifier.height(4.dp))

            Text("Dirección: ${customer.address}")

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (customer.isActive) "Activo" else "Inactivo",
                color = if (customer.isActive)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}