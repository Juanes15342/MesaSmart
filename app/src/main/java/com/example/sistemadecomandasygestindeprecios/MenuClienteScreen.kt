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
fun MenuClienteScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {

        // Encabezado restaurante
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🍽️", style = MaterialTheme.typography.displaySmall)
            Spacer(Modifier.height(4.dp))
            Text("MesaSmart Restaurante", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Mesa 3 · Salón principal",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(Modifier.height(24.dp))
        HorizontalDivider()
        Spacer(Modifier.height(20.dp))

        // ── Categoría: Entradas ──────────────────────────────
        CategoriaMenu("🥗 Entradas")
        ItemMenuCard("Patacones con hogao", "$12.000")
        ItemMenuCard("Empanadas criollas × 3", "$9.000")

        Spacer(Modifier.height(16.dp))

        // ── Categoría: Platos fuertes ────────────────────────
        CategoriaMenu("🍖 Platos fuertes")
        ItemMenuCard("Bandeja Paisa", "$28.000")
        ItemMenuCard("Ajiaco Santafereño", "$22.000")
        ItemMenuCard("Lechona Tolimense", "$35.000")

        Spacer(Modifier.height(16.dp))

        // ── Categoría: Bebidas sin licor ─────────────────────
        CategoriaMenu("🥤 Bebidas sin licor")
        ItemMenuCard("Limonada de coco", "$8.000")
        ItemMenuCard("Agua de panela fría", "$5.000")
        ItemMenuCard("Jugo de lulo", "$7.000")

        Spacer(Modifier.height(16.dp))

        // ── Categoría: Cócteles y licores ────────────────────
        CategoriaMenu("🍹 Cócteles y licores")
        ItemMenuCard("Michelada", "$12.000")
        ItemMenuCard("Aguardiente Antioqueño", "$10.000")

        Spacer(Modifier.height(28.dp))

        // Total acumulado (placeholder)
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Total del pedido", style = MaterialTheme.typography.titleMedium)
                Text("$0", style = MaterialTheme.typography.titleMedium)
            }
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { /* confirmar pedido */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Confirmar pedido")
        }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("← Volver al panel")
        }
    }
}

@Composable
fun CategoriaMenu(titulo: String) {
    Text(titulo, style = MaterialTheme.typography.titleSmall)
    Spacer(Modifier.height(8.dp))
}

@Composable
fun ItemMenuCard(nombre: String, precio: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(nombre, style = MaterialTheme.typography.bodyMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    precio,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.width(8.dp))
                Text("+", style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

