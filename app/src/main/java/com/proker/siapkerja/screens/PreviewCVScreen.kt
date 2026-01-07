package com.proker.siapkerja.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.proker.siapkerja.models.DataHolder
import com.proker.siapkerja.models.ItemPendidikan

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PreviewCVScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hasil CV Anda") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (DataHolder.templateId) {
                1 -> CVTemplateBlueSidebar()
                2 -> CVTemplateCleanMinimalist()
                3 -> CVTemplateModernBlue()
                else -> CVTemplateBlueSidebar()
            }
        }
    }
}

// ================== HELPER: LOGIKA TEXT PENDIDIKAN ==================
// Menggabungkan Status dan Jurusan agar rapi
fun getEducationDescription(item: ItemPendidikan): String {
    val status = if (item.isSedangMenempuh) "Sedang Berkuliah" else "Lulusan"
    val jurusan = if (item.jurusan.isNotEmpty()) "• ${item.jurusan}" else ""
    return "$status $jurusan"
}

// ================== DESAIN 1: BLUE SIDEBAR (RAPI & SPACED) ==================
@Composable
fun CVTemplateBlueSidebar() {
    val ttl = if (DataHolder.tempatLahir.isNotEmpty()) "${DataHolder.tempatLahir}, ${DataHolder.tanggalLahir}" else DataHolder.tanggalLahir

    Row(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        // SIDEBAR KIRI
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .heightIn(min = 1000.dp)
                .width(150.dp)
                .background(Color(0xFF1E88E5))
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(30.dp))

            if (DataHolder.fotoUri != null) {
                Image(
                    painter = rememberAsyncImagePainter(DataHolder.fotoUri),
                    contentDescription = null,
                    modifier = Modifier.size(100.dp).clip(CircleShape).background(Color.LightGray),
                    contentScale = ContentScale.Crop
                )
            } else {
                Icon(Icons.Default.Person, null, modifier = Modifier.size(80.dp), tint = Color.White)
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text("DATA PRIBADI", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            HorizontalDivider(color = Color.White, thickness = 1.dp, modifier = Modifier.padding(vertical = 8.dp))

            ContactItemSmall(ttl)
            ContactItemSmall(DataHolder.telepon)
            ContactItemSmall(DataHolder.email)
            ContactItemSmall(DataHolder.alamat)
        }

        // KONTEN KANAN
        Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(24.dp)) {
            Spacer(modifier = Modifier.height(30.dp))

            Text(DataHolder.nama.uppercase(), fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E88E5))
            Text(DataHolder.deskripsiDiri, fontSize = 13.sp, color = Color.DarkGray, modifier = Modifier.padding(top = 8.dp), lineHeight = 18.sp)

            Spacer(modifier = Modifier.height(32.dp))

            // --- PENDIDIKAN ---
            SectionHeader("PENDIDIKAN")
            DataHolder.listPendidikan.forEach { item ->
                val durasi = if (item.isSedangMenempuh) "${item.tahunMasuk} - Sekarang" else "${item.tahunMasuk} - ${item.tahunLulus}"

                Column(modifier = Modifier.padding(bottom = 12.dp)) {
                    Text(item.namaSekolah, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    Text(getEducationDescription(item), fontSize = 13.sp, color = Color.Black) // Status & Jurusan
                    Text(durasi, fontSize = 12.sp, color = Color.Gray) // Tahun
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- PENGALAMAN ---
            SectionHeader("PENGALAMAN KERJA")
            DataHolder.listPengalaman.forEach { item ->
                val durasi = if (item.isMasihBekerja) "${item.tglMasuk} - Sekarang" else "${item.tglMasuk} - ${item.tglKeluar}"

                Column(modifier = Modifier.padding(bottom = 12.dp)) {
                    Text(item.namaPerusahaan, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    Text(durasi, fontSize = 12.sp, color = Color.Gray)
                    Text(item.deskripsi, fontSize = 13.sp, modifier = Modifier.padding(top = 2.dp), lineHeight = 18.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            SectionHeader("KEAHLIAN")
            Text(DataHolder.keahlian, fontSize = 14.sp, lineHeight = 20.sp)
        }
    }
}

// ================== DESAIN 2: CLEAN MINIMALIST (RAPI & SPACED) ==================
@Composable
fun CVTemplateCleanMinimalist() {
    val ttl = if (DataHolder.tempatLahir.isNotEmpty()) "${DataHolder.tempatLahir}, ${DataHolder.tanggalLahir}" else DataHolder.tanggalLahir

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).background(Color.White).padding(32.dp)
    ) {
        // Header
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            if (DataHolder.fotoUri != null) {
                Image(
                    painter = rememberAsyncImagePainter(DataHolder.fotoUri),
                    contentDescription = null,
                    modifier = Modifier.size(120.dp).clip(CircleShape).border(1.dp, Color.Black, CircleShape),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = DataHolder.nama.uppercase(), fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp)
            Text(text = "${DataHolder.email}  |  ${DataHolder.telepon}", fontSize = 12.sp, color = Color.Gray)
            Text(text = DataHolder.alamat, fontSize = 12.sp, color = Color.Gray)
            Text(text = "Lahir: $ttl", fontSize = 12.sp, color = Color.Gray)
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 24.dp), color = Color.Black)

        Text("TENTANG SAYA", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Text(DataHolder.deskripsiDiri, modifier = Modifier.padding(top = 4.dp), fontSize = 14.sp, lineHeight = 20.sp)

        Spacer(modifier = Modifier.height(24.dp))

        // --- PENDIDIKAN ---
        Text("PENDIDIKAN", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        DataHolder.listPendidikan.forEach { item ->
            val durasi = if (item.isSedangMenempuh) "${item.tahunMasuk} - Sekarang" else "${item.tahunMasuk} - ${item.tahunLulus}"

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(item.namaSekolah, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    Text(getEducationDescription(item), fontSize = 13.sp, color = Color.DarkGray)
                }
                Text(durasi, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.Gray)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- PENGALAMAN ---
        Text("PENGALAMAN KERJA", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        DataHolder.listPengalaman.forEach { item ->
            val durasi = if (item.isMasihBekerja) "${item.tglMasuk} - Sekarang" else "${item.tglMasuk} - ${item.tglKeluar}"

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(item.namaPerusahaan, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    Text(item.deskripsi, fontSize = 13.sp, lineHeight = 18.sp, modifier = Modifier.padding(top = 2.dp))
                }
                Text(durasi, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.Gray)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("KEAHLIAN", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Text(DataHolder.keahlian, modifier = Modifier.padding(top = 4.dp), fontSize = 14.sp)
    }
}

// ================== DESAIN 3: MODERN BLUE CURVE (TIMELINE FIX) ==================
@Composable
fun CVTemplateModernBlue() {
    val darkBlue = Color(0xFF1F305E)
    val goldColor = Color(0xFFB08945)
    val ttl = if (DataHolder.tempatLahir.isNotEmpty()) "${DataHolder.tempatLahir}, ${DataHolder.tanggalLahir}" else DataHolder.tanggalLahir

    Row(modifier = Modifier.fillMaxSize().background(Color.White).verticalScroll(rememberScrollState())) {
        // --- SIDEBAR ---
        Column(
            modifier = Modifier
                .width(150.dp)
                .background(color = darkBlue, shape = RoundedCornerShape(topEnd = 80.dp, bottomEnd = 80.dp))
                .fillMaxHeight()
                .heightIn(min = 1000.dp)
                .padding(horizontal = 16.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(modifier = Modifier.size(110.dp).clip(CircleShape).border(3.dp, Color.White, CircleShape)) {
                if (DataHolder.fotoUri != null) {
                    Image(rememberAsyncImagePainter(DataHolder.fotoUri), null, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                } else {
                    Icon(Icons.Default.Person, null, modifier = Modifier.padding(10.dp).fillMaxSize(), tint = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            SidebarSection(Icons.Default.Person, "About Me")
            Text(DataHolder.deskripsiDiri.ifEmpty { "-" }, fontSize = 11.sp, color = Color.White, lineHeight = 16.sp)

            Spacer(modifier = Modifier.height(24.dp))

            SidebarSection(Icons.Default.Phone, "Contact")
            SidebarContactItem(Icons.Default.Phone, DataHolder.telepon)
            SidebarContactItem(Icons.Default.Email, DataHolder.email)

            Spacer(modifier = Modifier.height(24.dp))

            SidebarSection(Icons.Default.DateRange, "Personal")
            SidebarContactItem(Icons.Default.DateRange, ttl.ifEmpty { "-" })
            SidebarContactItem(Icons.Default.LocationOn, DataHolder.alamat)

            Spacer(modifier = Modifier.height(24.dp))

            SidebarSection(Icons.Default.Home, "Skills")
            Text("• " + DataHolder.keahlian.replace(",", "\n• "), color = Color.White, fontSize = 12.sp)
        }

        // --- KONTEN KANAN ---
        Column(modifier = Modifier.weight(1f).padding(24.dp)) {
            Text(DataHolder.nama.uppercase(), fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 36.sp)
            Text("Professional", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Gray)

            Spacer(modifier = Modifier.height(32.dp))

            // --- PENDIDIKAN ---
            BubbleHeader(Icons.Default.School, "Education", goldColor)
            Spacer(modifier = Modifier.height(16.dp))
            DataHolder.listPendidikan.forEach { item ->
                val durasi = if (item.isSedangMenempuh) "${item.tahunMasuk} - Sekarang" else "${item.tahunMasuk} - ${item.tahunLulus}"

                // Panggil TimelineItem dengan Deskripsi Lengkap
                TimelineItem(
                    year = durasi,
                    title = item.namaSekolah,
                    desc = getEducationDescription(item) // Teks: "Sedang Berkuliah • Informatika"
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Spacer(modifier = Modifier.height(32.dp))

            // --- PENGALAMAN ---
            BubbleHeader(Icons.Default.Work, "Experience", goldColor)
            Spacer(modifier = Modifier.height(16.dp))
            DataHolder.listPengalaman.forEach { item ->
                val durasi = if (item.isMasihBekerja) "${item.tglMasuk} - Sekarang" else "${item.tglMasuk} - ${item.tglKeluar}"

                TimelineItem(year = durasi, title = item.namaPerusahaan, desc = item.deskripsi)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

// ================== KOMPONEN PEMBANTU (HELPERS) ==================

@Composable
fun SectionHeader(title: String) {
    Column {
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E88E5))
        HorizontalDivider(color = Color(0xFF1E88E5), thickness = 2.dp, modifier = Modifier.padding(top = 4.dp, bottom = 12.dp).width(50.dp))
    }
}

@Composable
fun ContactItemSmall(text: String) {
    if (text.isNotEmpty()) {
        Text(text, color = Color.White.copy(alpha = 0.8f), fontSize = 11.sp, modifier = Modifier.padding(bottom = 8.dp))
    }
}

@Composable
fun SidebarSection(icon: ImageVector, title: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
    HorizontalDivider(color = Color.White, thickness = 1.dp, modifier = Modifier.padding(vertical = 8.dp))
}

@Composable
fun SidebarContactItem(icon: ImageVector, text: String) {
    if (text.isNotEmpty()) {
        Row(modifier = Modifier.padding(bottom = 8.dp)) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text, color = Color.White, fontSize = 11.sp)
        }
    }
}

@Composable
fun BubbleHeader(icon: ImageVector, title: String, color: Color) {
    Surface(
        color = color,
        shape = RoundedCornerShape(50),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

@Composable
fun TimelineItem(year: String, title: String, desc: String) {
    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        // Garis dan Titik
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(24.dp)) {
            Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(Color.Black))
            Box(modifier = Modifier.width(2.dp).weight(1f).background(Color.LightGray))
        }

        Spacer(modifier = Modifier.width(12.dp))

        // padding bawah agar tidak rapat dengan item berikutnya
        Column(modifier = Modifier.padding(bottom = 24.dp)) {
            Text(text = "($year)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(text = desc, fontSize = 13.sp, color = Color.Gray, lineHeight = 18.sp)
        }
    }
}