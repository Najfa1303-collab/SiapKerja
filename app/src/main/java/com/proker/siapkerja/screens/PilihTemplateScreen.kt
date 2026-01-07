package com.proker.siapkerja.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.proker.siapkerja.models.DataHolder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PilihTemplateScreen(
    onBack: () -> Unit,
    onTemplateSelected: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pilih Desain CV") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("Pilih tampilan yang cocok untukmu:", fontSize = 16.sp, color = Color.Gray)
            }

            // Pilihan 1: Blue Professional
            item {
                TemplateCard(
                    title = "Blue Professional",
                    color = Color(0xFF1E88E5),
                    desc = "Tampilan elegan dengan sidebar biru di kiri.",
                    onClick = {
                        DataHolder.templateId = 1
                        onTemplateSelected()
                    }
                )
            }

            // Pilihan 2: Clean Minimalist
            item {
                TemplateCard(
                    title = "Clean Minimalist",
                    color = Color(0xFF263238),
                    desc = "Tampilan bersih, simpel, dan to-the-point.",
                    onClick = {
                        DataHolder.templateId = 2
                        onTemplateSelected()
                    }
                )
            }
            // Pilihan 3: Modern Blue (Desain Fajar)
            item {
                TemplateCard(
                    title = "Modern Blue Curve",
                    color = Color(0xFF1A237E), // Biru Gelap
                    desc = "Desain sidebar lengkung dengan timeline modern.",
                    onClick = {
                        DataHolder.templateId = 3 // ID baru
                        onTemplateSelected()
                    }
                )
            }
        }
    }
}

@Composable
fun TemplateCard(title: String, color: Color, desc: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            // Kotak Preview Warna
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(color)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(text = desc, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}