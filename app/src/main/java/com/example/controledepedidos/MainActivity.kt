package com.example.controledepedidos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.controledepedidos.data.database.AppDatabase
import android.util.Log
import java.io.File
import java.io.PrintWriter
import com.example.controledepedidos.data.datastore.SettingsManager
import com.example.controledepedidos.data.repository.AppRepository
import com.example.controledepedidos.navigation.Screen
import com.example.controledepedidos.ui.screens.*
import com.example.controledepedidos.ui.theme.ControleDePedidosTheme
import com.example.controledepedidos.ui.viewmodel.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Install a default uncaught exception handler that writes a crash log to the app files directory
        try {
            val defaultHandler = Thread.getDefaultUncaughtExceptionHandler()
            Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
                try {
                    val crashFile = File(filesDir, "crash_log.txt")
                    PrintWriter(crashFile).use { pw ->
                        pw.println("Thread: ${thread.name}")
                        throwable.printStackTrace(pw)
                    }
                    Log.e("MainActivity", "App crashed. Stacktrace written to ${crashFile.absolutePath}")
                } catch (e: Exception) {
                    Log.e("MainActivity", "Failed to write crash log: ${e.message}", e)
                }
                // Delegate to the previous handler (may terminate the process)
                defaultHandler?.uncaughtException(thread, throwable)
            }
        } catch (e: Exception) {
            Log.e("MainActivity", "Could not set default exception handler: ${e.message}", e)
        }

        val database = AppDatabase.getDatabase(this)
        val repository = AppRepository(
            database.userDao(),
            database.customerDao(),
            database.productDao(),
            database.orderDao()
        )
        val settingsManager = SettingsManager(this)

        enableEdgeToEdge()
        setContent {
            val isDarkMode by settingsManager.isDarkMode.collectAsState(initial = false)

            ControleDePedidosTheme(darkTheme = isDarkMode) {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = Screen.Login.route) {
                    composable(Screen.Login.route) {
                        val loginViewModel: LoginViewModel = viewModel(factory = LoginViewModelFactory(repository))
                        LoginScreen(
                            viewModel = loginViewModel,
                            onLoginSuccess = {
                                navController.navigate(Screen.Home.route) {
                                    popUpTo(Screen.Login.route) { inclusive = true }
                                }
                            }
                        )
                    }
                    composable(Screen.Home.route) {
                        HomeScreen(onNavigate = { route -> navController.navigate(route) })
                    }
                    composable(Screen.Customers.route) {
                        val customerViewModel: CustomerViewModel = viewModel(factory = CustomerViewModelFactory(repository))
                        CustomerScreen(
                            viewModel = customerViewModel,
                            onAddCustomer = { navController.navigate(Screen.AddEditCustomer.passId()) },
                            onEditCustomer = { id -> navController.navigate(Screen.AddEditCustomer.passId(id)) }
                        )
                    }
                    composable(
                        route = Screen.AddEditCustomer.route,
                        arguments = listOf(navArgument("customerId") { defaultValue = -1 })
                    ) { backStackEntry ->
                        val customerId = backStackEntry.arguments?.getInt("customerId")
                        val customerViewModel: CustomerViewModel = viewModel(factory = CustomerViewModelFactory(repository))
                        AddEditCustomerScreen(
                            viewModel = customerViewModel,
                            customerId = customerId,
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                    composable(Screen.Products.route) {
                        val productViewModel: ProductViewModel = viewModel(factory = ProductViewModelFactory(repository))
                        ProductScreen(
                            viewModel = productViewModel,
                            onAddProduct = { navController.navigate(Screen.AddEditProduct.passId()) },
                            onEditProduct = { id -> navController.navigate(Screen.AddEditProduct.passId(id)) }
                        )
                    }
                    composable(
                        route = Screen.AddEditProduct.route,
                        arguments = listOf(navArgument("productId") { defaultValue = -1 })
                    ) { backStackEntry ->
                        val productId = backStackEntry.arguments?.getInt("productId")
                        val productViewModel: ProductViewModel = viewModel(factory = ProductViewModelFactory(repository))
                        AddEditProductScreen(
                            viewModel = productViewModel,
                            productId = productId,
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                    composable(Screen.Orders.route) {
                        val orderViewModel: OrderViewModel = viewModel(factory = OrderViewModelFactory(repository))
                        OrderScreen(
                            viewModel = orderViewModel,
                            onAddOrder = { navController.navigate(Screen.AddOrder.route) },
                            onEditOrder = { id -> navController.navigate(Screen.AddEditOrder.passId(id)) }
                        )
                    }
                    composable(Screen.AddOrder.route) {
                        val orderViewModel: OrderViewModel = viewModel(factory = OrderViewModelFactory(repository))
                        val customerViewModel: CustomerViewModel = viewModel(factory = CustomerViewModelFactory(repository))
                        val productViewModel: ProductViewModel = viewModel(factory = ProductViewModelFactory(repository))
                        AddOrderScreen(
                            orderViewModel = orderViewModel,
                            customerViewModel = customerViewModel,
                            productViewModel = productViewModel,
                            orderId = null,
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                    composable(
                        route = Screen.AddEditOrder.route,
                        arguments = listOf(navArgument("orderId") { defaultValue = -1 })
                    ) { backStackEntry ->
                        val orderId = backStackEntry.arguments?.getInt("orderId")
                        val orderViewModel: OrderViewModel = viewModel(factory = OrderViewModelFactory(repository))
                        val customerViewModel: CustomerViewModel = viewModel(factory = CustomerViewModelFactory(repository))
                        val productViewModel: ProductViewModel = viewModel(factory = ProductViewModelFactory(repository))
                        AddOrderScreen(
                            orderViewModel = orderViewModel,
                            customerViewModel = customerViewModel,
                            productViewModel = productViewModel,
                            orderId = orderId,
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                    composable(Screen.Settings.route) {
                        SettingsScreen(
                            settingsManager = settingsManager,
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
