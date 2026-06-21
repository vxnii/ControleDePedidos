package com.example.controledepedidos.data.repository

import com.example.controledepedidos.data.dao.*
import com.example.controledepedidos.data.entity.*
import kotlinx.coroutines.flow.Flow

class AppRepository(
    private val userDao: UserDao,
    private val customerDao: CustomerDao,
    private val productDao: ProductDao,
    private val orderDao: OrderDao
) {
    // User
    suspend fun login(username: String, password: String) = userDao.login(username, password)
    suspend fun insertUser(user: User) = userDao.insert(user)
    suspend fun getUserCount() = userDao.getUserCount()
    suspend fun getUserByUsername(username: String) = userDao.getUserByUsername(username)
    suspend fun updateUser(user: User) = userDao.update(user)

    // Customer
    fun getAllCustomers(): Flow<List<Customer>> = customerDao.getAllCustomers()
    suspend fun getCustomerById(id: Int) = customerDao.getCustomerById(id)
    suspend fun insertCustomer(customer: Customer) = customerDao.insert(customer)
    suspend fun updateCustomer(customer: Customer) = customerDao.update(customer)
    suspend fun deleteCustomer(customer: Customer) = customerDao.delete(customer)

    // Product
    fun getAllProducts(): Flow<List<Product>> = productDao.getAllProducts()
    suspend fun getProductById(id: Int) = productDao.getProductById(id)
    suspend fun insertProduct(product: Product) = productDao.insert(product)
    suspend fun updateProduct(product: Product) = productDao.update(product)
    suspend fun deleteProduct(product: Product) = productDao.delete(product)

    // Order
    fun getAllOrders(): Flow<List<OrderWithDetails>> = orderDao.getAllOrdersWithDetails()
    suspend fun getOrderById(id: Int) = orderDao.getOrderById(id)
    suspend fun insertOrder(order: Order) = orderDao.insert(order)
    suspend fun updateOrder(order: Order) = orderDao.update(order)
    suspend fun deleteOrder(order: Order) = orderDao.delete(order)
}
