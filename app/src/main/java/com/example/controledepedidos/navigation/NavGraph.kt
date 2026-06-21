package com.example.controledepedidos.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Home : Screen("home")
    object Customers : Screen("customers")
    object Products : Screen("products")
    object Orders : Screen("orders")
    object Settings : Screen("settings")
    object AddEditCustomer : Screen("add_edit_customer?customerId={customerId}") {
        fun passId(id: Int? = null) = "add_edit_customer?customerId=$id"
    }
    object AddEditProduct : Screen("add_edit_product?productId={productId}") {
        fun passId(id: Int? = null) = "add_edit_product?productId=$id"
    }
    object AddOrder : Screen("add_order")
    object AddEditOrder : Screen("add_edit_order?orderId={orderId}") {
        fun passId(id: Int? = null) = "add_edit_order?orderId=$id"
    }
}
