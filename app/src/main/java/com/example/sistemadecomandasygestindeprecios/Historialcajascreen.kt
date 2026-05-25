package com.example.sistemadecomandasygestindeprecios

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HistorialCajaScreen(onBack: () -> Unit) {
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
                Text("📋 Historial de Caja", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Jornadas cerradas",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            TextButton(onClick = onBack) { Text("← Volver") }
        }

        Spacer(Modifier.height(20.dp))

        // Registros de caja (placeholder)
        listOf(
            Triple("20 May 2026", "$485.000", "Efectivo · Tarjeta"),
            Triple("19 May 2026", "$312.000", "Efectivo · Transferencia"),
            Triple("18 May 2026", "$598.000", "Efectivo · Tarjeta · Transferencia"),
            Triple("17 May 2026", "$210.000", "Efectivo")
        ).forEach { (fecha, total, metodos) ->
            CajaCard(fecha, total, metodos)
        }
    }
}

@Composable
fun CajaCard(fecha: String, total: String, metodos: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(fecha, style = MaterialTheme.typography.bodyLarge)
                Text(
                    metodos,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(total, style = MaterialTheme.typography.bodyLarge)
                Text(
                    "Ver PDF →",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

