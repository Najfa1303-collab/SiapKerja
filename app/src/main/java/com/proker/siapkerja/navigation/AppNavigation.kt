package com.proker.siapkerja.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.proker.siapkerja.screens.HomeScreen
import com.proker.siapkerja.screens.FormDataScreen
import com.proker.siapkerja.screens.PreviewCVScreen
import com.proker.siapkerja.screens.PilihTemplateScreen


// Daftar semua halaman
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object FormData : Screen("form_data")
    object PilihTemplate : Screen("pilih_template")
    object PreviewCV : Screen("preview_cv")
    object EditFoto : Screen("edit_foto")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // Halaman Home
        composable(Screen.Home.route) {
            HomeScreen(
                onBuatCVClick = {
                    navController.navigate(Screen.FormData.route)
                },
                onEditFotoClick = {
                    navController.navigate(Screen.EditFoto.route)
                }
            )
        }

        // Halaman Pilih Template (BARU)
        composable(Screen.PilihTemplate.route) {
            PilihTemplateScreen(
                onBack = { navController.popBackStack() },
                onTemplateSelected = {
                    // Setelah pilih template, baru ke Preview
                    navController.navigate(Screen.PreviewCV.route)
                }
            )
        }
        // Halaman Form Data
        composable(Screen.FormData.route) {
            FormDataScreen(
                onBack = { navController.popBackStack() },
                onSimpanClicked = {
                    // Arahkan ke halaman Pilih Template (Bukan langsung preview)
                    navController.navigate(Screen.PilihTemplate.route)
                }
            )
        }

        // Halaman Preview CV (BARU)
        composable(Screen.PreviewCV.route) {
            PreviewCVScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // Halaman Edit Foto (sementara kosong dulu)
        composable(Screen.EditFoto.route) {
            PlaceholderScreen(
                title = "Edit Foto Formal",
                onBack = { navController.popBackStack() }
            )
        }
    }
}

// Halaman sementara (akan diganti nanti)
@Composable
fun PlaceholderScreen(
    title: String,
    onBack: () -> Unit
) {
    androidx.compose.foundation.layout.Column(
        modifier = androidx.compose.ui.Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
    ) {
        androidx.compose.material3.Text(
            text = title,
            fontSize = 24.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        )

        androidx.compose.foundation.layout.Spacer(
            modifier = androidx.compose.ui.Modifier.height(16.dp)
        )

        androidx.compose.material3.Text(
            text = "🚧 Dalam Pengembangan",
            fontSize = 16.sp
        )

        androidx.compose.foundation.layout.Spacer(
            modifier = androidx.compose.ui.Modifier.height(24.dp)
        )

        androidx.compose.material3.Button(onClick = onBack) {
            androidx.compose.material3.Text("← Kembali")
        }
    }
}