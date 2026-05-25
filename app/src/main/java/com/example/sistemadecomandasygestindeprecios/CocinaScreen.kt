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
fun CocinaScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {

        // Encabezado
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("👨‍🍳 Panel de Cocina", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Actualización cada 8 seg",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            TextButton(onClick = onBack) { Text("← Volver") }
        }

        Spacer(Modifier.height(16.dp))

        // Métricas del turno
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            MetricaCard("3", "Pendientes", Modifier.weight(1f))
            MetricaCard("2", "En preparación", Modifier.weight(1f))
            MetricaCard("7", "Listos hoy", Modifier.weight(1f))
        }

        Spacer(Modifier.height(20.dp))
        HorizontalDivider()
        Spacer(Modifier.height(16.dp))

        Text("Pedidos activos", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))

        // Pedido urgente (más de 15 min)
        PedidoCocinaCard(
            mesa = "Mesa 2",
            plato = "Bandeja Paisa",
            cantidad = 1,
            observacion = "Sin morcilla",
            estado = "pendiente",
            tiempoMin = 17,
            urgente = true
        )

        PedidoCocinaCard(
            mesa = "Mesa 4",
            plato = "Lechona Tolimense",
            cantidad = 2,
            observacion = "",
            estado = "en preparación",
            tiempoMin = 8,
            urgente = false
        )

        PedidoCocinaCard(
            mesa = "T-02",
            plato = "Ajiaco Santafereño",
            cantidad = 1,
            observacion = "Extra papa criolla",
            estado = "pendiente",
            tiempoMin = 4,
            urgente = false
        )
    }
}

@Composable
fun MetricaCard(valor: String, etiqueta: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(valor, style = MaterialTheme.typography.headlineMedium)
            Text(
                etiqueta,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun PedidoCocinaCard(
    mesa: String,
    plato: String,
    cantidad: Int,
    observacion: String,
    estado: String,
    tiempoMin: Int,
    urgente: Boolean
) {
    val containerColor = if (urgente)
        MaterialTheme.colorScheme.errorContainer
    else
        MaterialTheme.colorScheme.surfaceVariant

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(mesa, style = MaterialTheme.typography.labelMedium)
                Text(
                    if (urgente) "⚠️ $tiempoMin min — URGENTE" else "⏱ $tiempoMin min",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.height(6.dp))
            Text("$cantidad× $plato", style = MaterialTheme.typography.bodyLarge)
            if (observacion.isNotBlank()) {
                Text(
                    "Obs: $observacion",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.height(8.dp))
            SuggestionChip(
                onClick = {},
                label = { Text(estado) }
            )
        }
    }
}

