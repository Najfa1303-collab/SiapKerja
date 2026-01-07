package com.proker.siapkerja.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Ini adalah Pengganti Drawable
// Satu desain untuk semua tombol di aplikasi
@Composable
fun MainButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = Color(0xFF1E88E5) // Warna Biru Utama (Bisa diganti)
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth() // Selalu lebar penuh
            .height(55.dp), // Tinggi konsisten
        shape = RoundedCornerShape(12.dp), // Sudut melengkung (Drawable radius)
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            contentColor = Color.White
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp, // Efek bayangan
            pressedElevation = 8.dp
        )
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

// Tombol Kecil (Misal untuk tombol "+ Tambah")
@Composable
fun SmallAddButton(
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)), // Hijau
        modifier = Modifier.height(40.dp)
    ) {
        Text("+ Tambah", fontWeight = FontWeight.Bold)
    }
}