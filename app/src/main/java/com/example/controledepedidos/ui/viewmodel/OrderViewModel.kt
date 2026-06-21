package com.example.controledepedidos.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.controledepedidos.data.dao.OrderWithDetails
import com.example.controledepedidos.data.entity.Order
import com.example.controledepedidos.data.repository.AppRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OrderViewModel(private val repository: AppRepository) : ViewModel() {

    val orders: StateFlow<List<OrderWithDetails>> = repository.getAllOrders()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun saveOrder(order: Order) {
        viewModelScope.launch {
            repository.insertOrder(order)
        }
    }

    fun deleteOrder(orderWithDetails: OrderWithDetails) {
        viewModelScope.launch {
            repository.deleteOrder(orderWithDetails.toOrder())
        }
    }

    suspend fun getOrderById(id: Int): Order? {
        return repository.getOrderById(id)
    }

    fun deleteOrderDirect(order: Order) {
        viewModelScope.launch {
            repository.deleteOrder(order)
        }
    }
}

class OrderViewModelFactory(private val repository: AppRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(OrderViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return OrderViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
