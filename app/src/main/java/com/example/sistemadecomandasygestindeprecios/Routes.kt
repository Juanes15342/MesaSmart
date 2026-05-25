package com.example.sistemadecomandasygestindeprecios

import kotlinx.serialization.Serializable

// ── Rutas sin parámetros ──────────────────────────────────────

@Serializable
data object LoginRoute

@Serializable
data object HomeAdminRoute       // Panel principal / mesas

@Serializable
data object CocinaRoute          // Panel de cocina

@Serializable
data object BarRoute             // Panel de bar

@Serializable
data object InventarioRoute      // Control de stock

@Serializable
data object MenuClienteRoute     // Vista del cliente (QR)

@Serializable
data object HistorialCajaRoute   // Historial de cajas cerradas

// ── Rutas con parámetros ─────────────────────────────────────

// Detalle de una mesa: recibe id, nombre y zona
@Serializable
data class DetalleMesaRoute(
    val mesaId: String,
    val mesaNombre: String = "Mesa",
    val zona: String = "Salón principal"
)