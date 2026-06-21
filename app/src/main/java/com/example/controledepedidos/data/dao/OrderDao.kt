package com.example.controledepedidos.data.dao

import androidx.room.*
import com.example.controledepedidos.data.entity.Order
import com.example.controledepedidos.data.entity.Customer
import com.example.controledepedidos.data.entity.Product
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    @Query("""
        SELECT orders.id, orders.customerId, orders.productId, orders.quantity, 
               orders.orderDate, orders.orderTime, orders.totalValue,
               customers.name as customerName, products.name as productName 
        FROM orders 
        INNER JOIN customers ON orders.customerId = customers.id 
        INNER JOIN products ON orders.productId = products.id
    """)
    fun getAllOrdersWithDetails(): Flow<List<OrderWithDetails>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(order: Order)

    @Update
    suspend fun update(order: Order)

    @Query("SELECT * FROM orders WHERE id = :id")
    suspend fun getOrderById(id: Int): Order?

    @Delete
    suspend fun delete(order: Order)
}

data class OrderWithDetails(
    val id: Int,
    val customerId: Int,
    val productId: Int,
    val quantity: Int,
    val orderDate: String,
    val orderTime: String,
    val totalValue: Double,
    val customerName: String,
    val productName: String
) {
    // Converter para Order para compatibilidade
    fun toOrder(): Order = Order(
        id = id,
        customerId = customerId,
        productId = productId,
        quantity = quantity,
        orderDate = orderDate,
        orderTime = orderTime,
        totalValue = totalValue
    )
}
