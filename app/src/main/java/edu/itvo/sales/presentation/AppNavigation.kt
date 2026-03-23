package edu.itvo.sales.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.itvo.sales.presentation.product.create.CreateProductScreen
import edu.itvo.sales.presentation.product.list.ListProductScreen
import edu.itvo.sales.presentation.product.edit.EditProductScreen
import edu.itvo.sales.presentation.product.delete.DeleteProductScreen
import edu.itvo.sales.presentation.customer.list.ListCustomerScreen
import edu.itvo.sales.presentation.customer.create.CreateCustomerScreen
import edu.itvo.sales.presentation.customer.edit.EditCustomerScreen
import edu.itvo.sales.presentation.customer.delete.DeleteCustomerScreen
import androidx.navigation.NavHostController
import androidx.compose.ui.Modifier

@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    NavHost(
        navController = navController,
        startDestination = "product_list",
        modifier = modifier
    ) {

        composable("product_list") {
            ListProductScreen(navController = navController)
        }

        composable("create_product") {
            CreateProductScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable("edit_product/{code}") { backStackEntry ->
            val code = backStackEntry.arguments?.getString("code") ?: ""

            EditProductScreen(
                productCode = code,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable("delete_product/{code}") { backStackEntry ->
            val code = backStackEntry.arguments?.getString("code") ?: ""

            DeleteProductScreen(
                productCode = code,
                onNavigateBack = {
                    navController.popBackStack("product_list", false)
                }
            )
        }

        composable("customer_list") {
            ListCustomerScreen(navController = navController)
        }

        composable("create_customer") {
            CreateCustomerScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable("edit_customer/{code}") { backStackEntry ->
            val code = backStackEntry.arguments?.getString("code") ?: ""

            EditCustomerScreen(
                customerCode = code,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable("delete_customer/{code}") { backStackEntry ->
            val code = backStackEntry.arguments?.getString("code") ?: ""

            DeleteCustomerScreen(
                customerCode = code,
                onNavigateBack = {
                    navController.popBackStack("customer_list", false)
                }
            )
        }
    }
}