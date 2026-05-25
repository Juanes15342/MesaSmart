package com.example.sistemadecomandasygestindeprecios

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = LoginRoute,   // La app arranca en Login
        modifier = modifier
    ) {

        // ── Login ─────────────────────────────────────────────
        composable<LoginRoute> {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(HomeAdminRoute) {
                        // Limpia el back stack: no se puede volver al login
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                }
            )
        }

        // ── Panel principal (Administrador / Caja) ────────────
        composable<HomeAdminRoute> {
            HomeAdminScreen(
                onNavigateToMesa = { id, nombre, zona ->
                    navController.navigate(
                        DetalleMesaRoute(mesaId = id, mesaNombre = nombre, zona = zona)
                    )
                },
                onNavigateToCocina     = { navController.navigate(CocinaRoute) },
                onNavigateToBar        = { navController.navigate(BarRoute) },
                onNavigateToInventario = { navController.navigate(InventarioRoute) },
                onNavigateToHistorial  = { navController.navigate(HistorialCajaRoute) },
                onNavigateToMenuCliente = { navController.navigate(MenuClienteRoute) },
                onLogout = {
                    navController.navigate(LoginRoute) {
                        popUpTo(HomeAdminRoute) { inclusive = true }
                    }
                }
            )
        }

        // ── Detalle de mesa ───────────────────────────────────
        composable<DetalleMesaRoute> { backStackEntry ->
            val args: DetalleMesaRoute = backStackEntry.toRoute()
            DetalleMesaScreen(
                mesaId     = args.mesaId,
                mesaNombre = args.mesaNombre,
                zona       = args.zona,
                onBack     = { navController.popBackStack() }
            )
        }

        // ── Panel cocina ──────────────────────────────────────
        composable<CocinaRoute> {
            CocinaScreen(onBack = { navController.popBackStack() })
        }

        // ── Panel bar ─────────────────────────────────────────
        composable<BarRoute> {
            BarScreen(onBack = { navController.popBackStack() })
        }

        // ── Inventario / Stock ────────────────────────────────
        composable<InventarioRoute> {
            InventarioScreen(onBack = { navController.popBackStack() })
        }

        // ── Menú cliente (QR) ─────────────────────────────────
        composable<MenuClienteRoute> {
            MenuClienteScreen(onBack = { navController.popBackStack() })
        }

        // ── Historial de caja ─────────────────────────────────
        composable<HistorialCajaRoute> {
            HistorialCajaScreen(onBack = { navController.popBackStack() })
        }
    }
}