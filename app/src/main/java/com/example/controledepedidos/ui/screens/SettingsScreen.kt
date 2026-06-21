package com.example.controledepedidos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.controledepedidos.data.datastore.SettingsManager
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    settingsManager: SettingsManager,
    onNavigateBack: () -> Unit
) {
    val isDarkMode by settingsManager.isDarkMode.collectAsState(initial = false)
    val userName by settingsManager.userName.collectAsState(initial = "")
    val scope = rememberCoroutineScope()
    
    var nameInput by remember { mutableStateOf(userName) }

    LaunchedEffect(userName) {
        nameInput = userName
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Configurações") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Tema Escuro")
                Switch(
                    checked = isDarkMode,
                    onCheckedChange = { scope.launch { settingsManager.setDarkMode(it) } }
                )
            }

            OutlinedTextField(
                value = nameInput,
                onValueChange = { nameInput = it },
                label = { Text("Nome do Usuário") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    scope.launch {
                        settingsManager.setUserName(nameInput)
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Salvar Configurações")
            }
        }
    }
}
