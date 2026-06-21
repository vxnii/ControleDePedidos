package com.example.controledepedidos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigate: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Controle de Pedidos") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Bem-vindo ao Sistema de Gestão!",
                style = MaterialTheme.typography.headlineSmall
            )
            
            val menuItems = listOf(
                MenuItem("Clientes", Icons.Default.Person, "customers"),
                MenuItem("Produtos", Icons.Default.ShoppingCart, "products"),
                MenuItem("Pedidos", Icons.Default.List, "orders"),
                MenuItem("Configurações", Icons.Default.Settings, "settings")
            )

            menuItems.forEach { item ->
                Card(
                    onClick = { onNavigate(item.route) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(item.icon, contentDescription = null)
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(item.label, style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}

data class MenuItem(val label: String, val icon: ImageVector, val route: String)
