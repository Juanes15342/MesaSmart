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
fun BarScreen(onBack: () -> Unit) {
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
                Text("🍹 Panel de Bar", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Solo bebidas y cócteles",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            TextButton(onClick = onBack) { Text("← Volver") }
        }

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            MetricaCard("2", "Pendientes", Modifier.weight(1f))
            MetricaCard("1", "En preparación", Modifier.weight(1f))
            MetricaCard("5", "Listos hoy", Modifier.weight(1f))
        }

        Spacer(Modifier.height(20.dp))
        HorizontalDivider()
        Spacer(Modifier.height(16.dp))

        Text("Pedidos de bebidas activos", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))

        PedidoCocinaCard(
            mesa = "T-02",
            plato = "Limonada de coco",
            cantidad = 2,
            observacion = "Sin azúcar",
            estado = "pendiente",
            tiempoMin = 16,
            urgente = true
        )

        PedidoCocinaCard(
            mesa = "Mesa 4",
            plato = "Michelada",
            cantidad = 3,
            observacion = "",
            estado = "en preparación",
            tiempoMin = 6,
            urgente = false
        )

        PedidoCocinaCard(
            mesa = "Mesa 2",
            plato = "Agua de panela fría",
            cantidad = 1,
            observacion = "Con limón",
            estado = "pendiente",
            tiempoMin = 2,
            urgente = false
        )
    }
}
