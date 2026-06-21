package com.example.controledepedidos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.controledepedidos.data.dao.OrderWithDetails
import com.example.controledepedidos.data.entity.Order
import com.example.controledepedidos.ui.viewmodel.CustomerViewModel
import com.example.controledepedidos.ui.viewmodel.OrderViewModel
import com.example.controledepedidos.ui.viewmodel.ProductViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderScreen(
    viewModel: OrderViewModel,
    onAddOrder: () -> Unit,
    onEditOrder: (Int) -> Unit
) {
    val orders by viewModel.orders.collectAsState()
    var orderToDelete by remember { mutableStateOf<OrderWithDetails?>(null) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Pedidos") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddOrder) {
                Icon(Icons.Default.Add, contentDescription = "Novo Pedido")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(orders) { orderWithDetails ->
                OrderItem(
                    orderWithDetails = orderWithDetails,
                    onEdit = { onEditOrder(orderWithDetails.id) },
                    onDelete = { orderToDelete = orderWithDetails }
                )
            }
        }

        orderToDelete?.let { item ->
            AlertDialog(
                onDismissRequest = { orderToDelete = null },
                title = { Text("Excluir Pedido") },
                text = { Text("Deseja excluir o pedido de ${item.customerName}?") },
                confirmButton = {
                    TextButton(onClick = {
                        viewModel.deleteOrder(item)
                        orderToDelete = null
                    }) {
                        Text("Excluir")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { orderToDelete = null }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun OrderItem(
    orderWithDetails: OrderWithDetails,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "Cliente: ${orderWithDetails.customerName}", style = MaterialTheme.typography.titleMedium)
                Text(text = "Produto: ${orderWithDetails.productName}", style = MaterialTheme.typography.bodyMedium)
                Text(text = "Qtd: ${orderWithDetails.quantity} | Total: R$ ${orderWithDetails.totalValue}", style = MaterialTheme.typography.bodyMedium)
                Text(text = "Data: ${orderWithDetails.orderDate} ${orderWithDetails.orderTime}", style = MaterialTheme.typography.bodySmall)
            }
            Row {
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar")
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Excluir")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddOrderScreen(
    orderViewModel: OrderViewModel,
    customerViewModel: CustomerViewModel,
    productViewModel: ProductViewModel,
    orderId: Int?,
    onNavigateBack: () -> Unit
) {
    val customers by customerViewModel.customers.collectAsState()
    val products by productViewModel.products.collectAsState()

    var selectedCustomerId by remember { mutableStateOf<Int?>(null) }
    var selectedProductId by remember { mutableStateOf<Int?>(null) }
    var quantity by remember { mutableStateOf("1") }
    
    var date by remember { mutableStateOf(SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())) }
    var time by remember { mutableStateOf(SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())) }

    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val datePickerState = rememberDatePickerState()
    val timePickerState = rememberTimePickerState()

    LaunchedEffect(orderId) {
        if (orderId != null && orderId != -1) {
            val existing = orderViewModel.getOrderById(orderId)
            existing?.let {
                selectedCustomerId = it.customerId
                selectedProductId = it.productId
                quantity = it.quantity.toString()
                date = it.orderDate
                time = it.orderTime
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Novo Pedido") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (errorMessage.isNotEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            // Cliente Dropdown (Simulated with simple Buttons for brevity, but could be a proper Exposed Dropdown)
            Text("Selecionar Cliente:")
            customers.forEach { customer ->
                FilterChip(
                    selected = selectedCustomerId == customer.id,
                    onClick = { selectedCustomerId = customer.id },
                    label = { Text(customer.name) }
                )
            }

            Text("Selecionar Produto:")
            products.forEach { product ->
                FilterChip(
                    selected = selectedProductId == product.id,
                    onClick = { selectedProductId = product.id },
                    label = { Text("${product.name} (R$ ${product.price})") }
                )
            }

            OutlinedTextField(
                value = quantity,
                onValueChange = { quantity = it },
                label = { Text("Quantidade") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { showDatePicker = true }, modifier = Modifier.weight(1f)) {
                    Text("Data: $date")
                }
                Button(onClick = { showTimePicker = true }, modifier = Modifier.weight(1f)) {
                    Text("Hora: $time")
                }
            }

            Button(
                onClick = {
                    val product = products.find { it.id == selectedProductId }
                    when {
                        selectedCustomerId == null -> errorMessage = "Selecione um cliente"
                        product == null -> errorMessage = "Selecione um produto"
                        quantity.isBlank() -> errorMessage = "Quantidade é obrigatória"
                        quantity.toIntOrNull() == null -> errorMessage = "Quantidade deve ser um número inteiro"
                        (quantity.toIntOrNull() ?: 0) <= 0 -> errorMessage = "Quantidade deve ser maior que zero"
                        (quantity.toIntOrNull() ?: 0) > product.stockQuantity -> errorMessage = "Quantidade indisponível no estoque"
                        else -> {
                            val totalValue = (quantity.toIntOrNull() ?: 0) * product.price
                            orderViewModel.saveOrder(Order(
                                customerId = selectedCustomerId!!,
                                productId = selectedProductId!!,
                                quantity = quantity.toIntOrNull() ?: 1,
                                orderDate = date,
                                orderTime = time,
                                totalValue = totalValue
                            ))
                            onNavigateBack()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedCustomerId != null && selectedProductId != null
            ) {
                Text("Finalizar Pedido")
            }
        }

        if (showDatePicker) {
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(onClick = {
                        val selectedDate = datePickerState.selectedDateMillis?.let {
                            SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(it))
                        } ?: date
                        date = selectedDate
                        showDatePicker = false
                    }) { Text("OK") }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

        if (showTimePicker) {
            AlertDialog(
                onDismissRequest = { showTimePicker = false },
                confirmButton = {
                    TextButton(onClick = {
                        time = String.format("%02d:%02d", timePickerState.hour, timePickerState.minute)
                        showTimePicker = false
                    }) { Text("OK") }
                },
                text = {
                    TimePicker(state = timePickerState)
                }
            )
        }
    }
}
