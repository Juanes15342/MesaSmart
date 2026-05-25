package com.example.sistemadecomandasygestindeprecios

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun HomeAdminScreen(
    onNavigateToMesa: (String, String, String) -> Unit,
    onNavigateToCocina: () -> Unit,
    onNavigateToBar: () -> Unit,
    onNavigateToInventario: () -> Unit,
    onNavigateToHistorial: () -> Unit,
    onNavigateToMenuCliente: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("MesaSmart", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Panel de Administración",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            TextButton(onClick = onLogout) {
                Text("Cerrar sesión")
            }
        }

        Spacer(Modifier.height(24.dp))
        HorizontalDivider()
        Spacer(Modifier.height(24.dp))

        Text("Módulos del sistema", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ModuloCard("👨‍🍳", "Cocina", Modifier.weight(1f), onNavigateToCocina)
            ModuloCard("🍹", "Bar", Modifier.weight(1f), onNavigateToBar)
            ModuloCard("📦", "Inventario", Modifier.weight(1f), onNavigateToInventario)
        }

        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ModuloCard("📋", "Historial\nde caja", Modifier.weight(1f), onNavigateToHistorial)
            ModuloCard("📱", "Menú\ncliente", Modifier.weight(1f), onNavigateToMenuCliente)
            Spacer(modifier = Modifier.weight(1f))
        }

        Spacer(Modifier.height(28.dp))
        HorizontalDivider()
        Spacer(Modifier.height(20.dp))

        Text("Mesas — Salón principal", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MesaCard("1", "Mesa 1", "libre", "Salón principal", Modifier.weight(1f), onNavigateToMesa)
            MesaCard("2", "Mesa 2", "ocupada", "Salón principal", Modifier.weight(1f), onNavigateToMesa)
            MesaCard("3", "Mesa 3", "libre", "Salón principal", Modifier.weight(1f), onNavigateToMesa)
        }
        
        Spacer(Modifier.height(10.dp))
        
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MesaCard("4", "Mesa 4", "ocupada", "Salón principal", Modifier.weight(1f), onNavigateToMesa)
            MesaCard("5", "Mesa 5", "libre", "Salón principal", Modifier.weight(1f), onNavigateToMesa)
            MesaCard("6", "Mesa 6", "libre", "Salón principal", Modifier.weight(1f), onNavigateToMesa)
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun ModuloCard(icono: String, nombre: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = modifier, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
        Column(modifier = Modifier.padding(12.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(icono, style = MaterialTheme.typography.titleLarge)
            Text(nombre, style = MaterialTheme.typography.labelMedium, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun MesaCard(id: String, nombre: String, estado: String, zona: String, modifier: Modifier = Modifier, onNavigate: (String, String, String) -> Unit) {
    val esOcupada = estado == "ocupada"
    Card(onClick = { onNavigate(id, nombre, zona) }, modifier = modifier, colors = CardDefaults.cardColors(containerColor = if (esOcupada) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.surfaceVariant)) {
        Column(modifier = Modifier.padding(10.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(if (esOcupada) "🔴" else "🟢")
            Text(nombre, style = MaterialTheme.typography.labelMedium)
            Text(estado, style = MaterialTheme.typography.labelSmall)
        }
    }
}
