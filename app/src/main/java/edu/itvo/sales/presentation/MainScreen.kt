package edu.itvo.sales.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding

@Composable
fun MainScreen() {

    val navController = rememberNavController()
    val currentRoute =
        navController.currentBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {

                NavigationBarItem(
                    selected = currentRoute == "product_list",
                    onClick = {
                        navController.navigate("product_list") {
                            popUpTo("product_list")
                            launchSingleTop = true
                        }
                    },
                    label = { Text("Productos") },
                    icon = { }
                )

                NavigationBarItem(
                    selected = currentRoute == "customer_list",
                    onClick = {
                        navController.navigate("customer_list") {
                            popUpTo("customer_list")
                            launchSingleTop = true
                        }
                    },
                    label = { Text("Clientes") },
                    icon = { }
                )
            }
        }
    ) { padding ->

        AppNavigation(
            navController = navController,
            modifier = Modifier.padding(padding)
        )
    }
}