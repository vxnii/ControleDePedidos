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
import com.example.controledepedidos.data.entity.Product
import com.example.controledepedidos.ui.viewmodel.ProductViewModel
import com.example.controledepedidos.ui.components.PriceTextField
import com.example.controledepedidos.ui.components.NumberTextField
import com.example.controledepedidos.ui.components.isValidPrice

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen(
    viewModel: ProductViewModel,
    onAddProduct: () -> Unit,
    onEditProduct: (Int) -> Unit
) {
    val products by viewModel.products.collectAsState()
    var productToDelete by remember { mutableStateOf<Product?>(null) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Produtos") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddProduct) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar Produto")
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
            items(products) { product ->
                ProductItem(
                    product = product,
                    onEdit = { onEditProduct(product.id) },
                    onDelete = { productToDelete = product }
                )
            }
        }

        productToDelete?.let { product ->
            AlertDialog(
                onDismissRequest = { productToDelete = null },
                title = { Text("Excluir Produto") },
                text = { Text("Deseja realmente excluir o produto ${product.name}?") },
                confirmButton = {
                    TextButton(onClick = {
                        viewModel.deleteProduct(product)
                        productToDelete = null
                    }) {
                        Text("Excluir")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { productToDelete = null }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun ProductItem(
    product: Product,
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
                Text(text = product.name, style = MaterialTheme.typography.titleMedium)
                Text(text = product.description, style = MaterialTheme.typography.bodyMedium)
                Text(text = "R$ ${product.price}", style = MaterialTheme.typography.bodySmall)
                Text(text = "Estoque: ${product.stockQuantity}", style = MaterialTheme.typography.bodySmall)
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
fun AddEditProductScreen(
    viewModel: ProductViewModel,
    productId: Int?,
    onNavigateBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var stockQuantity by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    LaunchedEffect(productId) {
        if (productId != null && productId != -1) {
            viewModel.getProductById(productId)?.let {
                name = it.name
                description = it.description
                price = it.price.toString()
                stockQuantity = it.stockQuantity.toString()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (productId == null || productId == -1) "Novo Produto" else "Editar Produto") },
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
            OutlinedTextField(
                value = description,
                onValueChange = {
                    description = it
                    errorMessage = ""
                },
                label = { Text("Descrição") },
                modifier = Modifier.fillMaxWidth(),
                maxLines = 3
            )
            PriceTextField(
                value = price,
                onValueChange = {
                    price = it
                    errorMessage = ""
                },
                label = "Valor",
                modifier = Modifier.fillMaxWidth()
            )
            NumberTextField(
                value = stockQuantity,
                onValueChange = {
                    stockQuantity = it
                    errorMessage = ""
                },
                label = "Quantidade em Estoque",
                modifier = Modifier.fillMaxWidth()
            )
            
            Button(
                onClick = {
                    // Validação
                    when {
                        name.isBlank() -> errorMessage = "Nome é obrigatório"
                        description.isBlank() -> errorMessage = "Descrição é obrigatória"
                        price.isBlank() -> errorMessage = "Valor é obrigatório"
                        !isValidPrice(price) -> errorMessage = "Valor deve ser um número válido e positivo"
                        stockQuantity.isBlank() -> errorMessage = "Quantidade em estoque é obrigatória"
                        stockQuantity.toIntOrNull() == null -> errorMessage = "Quantidade deve ser um número inteiro"
                        else -> {
                            viewModel.saveProduct(Product(
                                id = if (productId == -1) 0 else productId ?: 0,
                                name = name,
                                description = description,
                                price = price.toDoubleOrNull() ?: 0.0,
                                stockQuantity = stockQuantity.toIntOrNull() ?: 0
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
