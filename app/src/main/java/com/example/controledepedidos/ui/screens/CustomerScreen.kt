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
import com.example.controledepedidos.data.entity.Customer
import com.example.controledepedidos.ui.viewmodel.CustomerViewModel
import com.example.controledepedidos.ui.components.PhoneTextField
import com.example.controledepedidos.ui.components.EmailTextField
import com.example.controledepedidos.ui.components.isValidEmail
import com.example.controledepedidos.ui.components.isValidPhone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerScreen(
    viewModel: CustomerViewModel,
    onAddCustomer: () -> Unit,
    onEditCustomer: (Int) -> Unit
) {
    val customers by viewModel.customers.collectAsState()
    var customerToDelete by remember { mutableStateOf<Customer?>(null) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Clientes") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddCustomer) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar Cliente")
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
            items(customers) { customer ->
                CustomerItem(
                    customer = customer,
                    onEdit = { onEditCustomer(customer.id) },
                    onDelete = { customerToDelete = customer }
                )
            }
        }

        customerToDelete?.let { customer ->
            AlertDialog(
                onDismissRequest = { customerToDelete = null },
                title = { Text("Excluir Cliente") },
                text = { Text("Deseja realmente excluir o cliente ${customer.name}?") },
                confirmButton = {
                    TextButton(onClick = {
                        viewModel.deleteCustomer(customer)
                        customerToDelete = null
                    }) {
                        Text("Excluir")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { customerToDelete = null }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun CustomerItem(
    customer: Customer,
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
                Text(text = customer.name, style = MaterialTheme.typography.titleMedium)
                Text(text = customer.phone, style = MaterialTheme.typography.bodyMedium)
                Text(text = customer.email, style = MaterialTheme.typography.bodySmall)
                Text(text = customer.city, style = MaterialTheme.typography.bodySmall)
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
fun AddEditCustomerScreen(
    viewModel: CustomerViewModel,
    customerId: Int?,
    onNavigateBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    LaunchedEffect(customerId) {
        if (customerId != null && customerId != -1) {
            viewModel.getCustomerById(customerId)?.let {
                name = it.name
                phone = it.phone
                email = it.email
                city = it.city
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (customerId == null || customerId == -1) "Novo Cliente" else "Editar Cliente") },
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

            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                    errorMessage = ""
                },
                label = { Text("Nome") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            PhoneTextField(
                value = phone,
                onValueChange = {
                    phone = it
                    errorMessage = ""
                },
                label = "Telefone",
                modifier = Modifier.fillMaxWidth()
            )
            EmailTextField(
                value = email,
                onValueChange = {
                    email = it
                    errorMessage = ""
                },
                label = "E-mail",
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = city,
                onValueChange = {
                    city = it
                    errorMessage = ""
                },
                label = { Text("Cidade") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Button(
                onClick = {
                    // Validação
                    when {
                        name.isBlank() -> errorMessage = "Nome é obrigatório"
                        phone.isBlank() -> errorMessage = "Telefone é obrigatório"
                        !isValidPhone(phone) -> errorMessage = "Telefone inválido (mínimo 10 dígitos)"
                        email.isBlank() -> errorMessage = "E-mail é obrigatório"
                        !isValidEmail(email) -> errorMessage = "E-mail inválido"
                        city.isBlank() -> errorMessage = "Cidade é obrigatória"
                        else -> {
                            viewModel.saveCustomer(Customer(
                                id = if (customerId == -1) 0 else customerId ?: 0,
                                name = name,
                                phone = phone,
                                email = email,
                                city = city
                            ))
                            onNavigateBack()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Salvar")
            }
        }
    }
}
