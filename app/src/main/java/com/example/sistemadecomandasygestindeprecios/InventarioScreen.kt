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
fun InventarioScreen(onBack: () -> Unit) {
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
                Text("📦 Inventario", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Control de stock cocina y bar",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            TextButton(onClick = onBack) { Text("← Volver") }
        }

        Spacer(Modifier.height(20.dp))

        // ── Stock Cocina ────────────────────────────────────
        Text("Stock — Cocina", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(10.dp))

        listOf(
            Triple("Carne de res", "12 kg", false),
            Triple("Papa criolla", "8 kg", false),
            Triple("Chorizo", "3 kg", true),       // bajo mínimo
            Triple("Arroz", "20 kg", false),
            Triple("Aguacate", "2 unidades", true)  // bajo mínimo
        ).forEach { (producto, cantidad, bajoMinimo) ->
            ProductoInventarioCard(producto, cantidad, bajoMinimo)
        }

        Spacer(Modifier.height(20.dp))

        // ── Stock Bar ───────────────────────────────────────
        Text("Stock — Bar", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(10.dp))

        listOf(
            Triple("Limones", "30 unidades", false),
            Triple("Coco rallado", "1 kg", true),   // bajo mínimo
            Triple("Cerveza", "24 botellas", false),
            Triple("Agua con gas", "6 botellas", true)
        ).forEach { (producto, cantidad, bajoMinimo) ->
            ProductoInventarioCard(producto, cantidad, bajoMinimo)
        }
    }
}

@Composable
fun ProductoInventarioCard(
    nombre: String,
    cantidad: String,
    bajoMinimo: Boolean
) {
    val containerColor = if (bajoMinimo)
        MaterialTheme.colorScheme.errorContainer
    else
        MaterialTheme.colorScheme.surfaceVariant

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(if (bajoMinimo) "⚠️ " else "✅ ")
                Text(nombre, style = MaterialTheme.typography.bodyMedium)
            }
            Text(
                cantidad,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

