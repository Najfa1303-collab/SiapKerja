package com.proker.siapkerja.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.rememberAsyncImagePainter
import com.proker.siapkerja.models.DataHolder
import com.proker.siapkerja.models.ItemPendidikan
import com.proker.siapkerja.models.ItemPengalaman
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
// Pastikan Import Button Custom ada
import com.proker.siapkerja.components.MainButton
import com.proker.siapkerja.components.SmallAddButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormDataScreen(onBack: () -> Unit, onSimpanClicked: () -> Unit) {
    var currentStep by remember { mutableIntStateOf(1) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Langkah $currentStep dari 3") },
                navigationIcon = {
                    IconButton(onClick = { if (currentStep > 1) currentStep-- else onBack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Kembali")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues).padding(16.dp)) {
            when (currentStep) {
                1 -> StepDataDiri(onNext = { currentStep = 2 })
                2 -> StepPendidikan(onNext = { currentStep = 3 })
                3 -> StepPengalaman(onSimpan = { onSimpanClicked() })
            }
        }
    }
}

// ================= STEP 1: DATA DIRI =================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StepDataDiri(onNext: () -> Unit) {
    var nama by remember { mutableStateOf(DataHolder.nama) }
    var tempatLahir by remember { mutableStateOf(DataHolder.tempatLahir) }
    var tanggalLahir by remember { mutableStateOf(DataHolder.tanggalLahir) }
    var email by remember { mutableStateOf(DataHolder.email) }
    var telepon by remember { mutableStateOf(DataHolder.telepon) }
    var alamat by remember { mutableStateOf(DataHolder.alamat) }
    var deskripsi by remember { mutableStateOf(DataHolder.deskripsiDiri) }
    var keahlian by remember { mutableStateOf(DataHolder.keahlian) }
    var imageUri by remember { mutableStateOf(DataHolder.fotoUri) }
    val datePickerState = rememberDatePickerState()
    var showDatePicker by remember { mutableStateOf(false) }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        val formatter = SimpleDateFormat("dd MMMM yyyy", Locale("id", "ID"))
                        tanggalLahir = formatter.format(Date(it))
                    }
                    showDatePicker = false
                }) { Text("Pilih") }
            }
        ) { DatePicker(state = datePickerState) }
    }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { imageUri = it }

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Text("Data Pribadi", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))
        Box(modifier = Modifier.size(100.dp).clip(CircleShape).border(2.dp, Color.Gray, CircleShape).align(Alignment.CenterHorizontally).clickable { launcher.launch("image/*") }, contentAlignment = Alignment.Center) {
            if (imageUri != null) Image(rememberAsyncImagePainter(imageUri), null, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop) else Icon(Icons.Default.PhotoCamera, null, tint = Color.Gray)
        }
        Spacer(modifier = Modifier.height(24.dp))
        InputForm("Nama Lengkap", nama, { nama = it })
        InputForm("Tempat Lahir", tempatLahir, { tempatLahir = it })
        OutlinedTextField(value = tanggalLahir, onValueChange = {}, label = { Text("Tanggal Lahir") }, modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp).clickable { showDatePicker = true }, enabled = false, readOnly = true, colors = OutlinedTextFieldDefaults.colors(disabledTextColor = Color.Black, disabledBorderColor = Color.Gray, disabledLabelColor = Color.Black), trailingIcon = { Icon(Icons.Default.CalendarToday, null) })
        InputForm("Email", email, { email = it }, KeyboardType.Email)
        InputForm("No Telepon", telepon, { telepon = it }, KeyboardType.Phone)
        InputForm("Alamat", alamat, { alamat = it })
        InputForm("Tentang Saya", deskripsi, { deskripsi = it }, isMultiLine = true)
        InputForm("Keahlian (Pisahkan koma)", keahlian, { keahlian = it }, isMultiLine = true)

        Spacer(modifier = Modifier.height(24.dp))


        MainButton(
            text = "Lanjut ke Pendidikan →",
            onClick = {
                DataHolder.nama = nama; DataHolder.tempatLahir = tempatLahir; DataHolder.tanggalLahir = tanggalLahir; DataHolder.email = email; DataHolder.telepon = telepon; DataHolder.alamat = alamat; DataHolder.deskripsiDiri = deskripsi; DataHolder.keahlian = keahlian; DataHolder.fotoUri = imageUri
                onNext()
            }
        )
    }
}

// ================= STEP 2: PENDIDIKAN =================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StepPendidikan(onNext: () -> Unit) {
    var sekolahInput by remember { mutableStateOf("") }
    var jurusanInput by remember { mutableStateOf("") }
    var thMasukInput by remember { mutableStateOf("") }
    var thLulusInput by remember { mutableStateOf("") }

    val statusOptions = listOf("Sudah Lulus", "Sedang Menempuh")
    var selectedStatus by remember { mutableStateOf(statusOptions[0]) }
    var expandedStatus by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        Text("Riwayat Pendidikan", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))

        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
            Column(modifier = Modifier.padding(16.dp)) {
                InputForm("Nama Sekolah / Univ", sekolahInput, { sekolahInput = it })
                InputForm("Jurusan (Opsional)", jurusanInput, { jurusanInput = it })

                ExposedDropdownMenuBox(
                    expanded = expandedStatus,
                    onExpandedChange = { expandedStatus = !expandedStatus },
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    OutlinedTextField(
                        value = selectedStatus,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Status Pendidikan") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedStatus) },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = expandedStatus,
                        onDismissRequest = { expandedStatus = false }
                    ) {
                        statusOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    selectedStatus = option
                                    expandedStatus = false
                                    if (option == "Sedang Menempuh") {
                                        thLulusInput = "Sekarang"
                                    } else {
                                        thLulusInput = ""
                                    }
                                }
                            )
                        }
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = thMasukInput, onValueChange = { if (it.length <= 4) thMasukInput = it },
                        label = { Text("Thn Masuk") }, modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                    OutlinedTextField(
                        value = thLulusInput,
                        onValueChange = { if (it.length <= 4) thLulusInput = it },
                        label = { Text("Thn Lulus") },
                        modifier = Modifier.weight(1f),
                        enabled = selectedStatus == "Sudah Lulus",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                }

                Box(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), contentAlignment = Alignment.CenterEnd) {
                    SmallAddButton(
                        onClick = {
                            if (sekolahInput.isNotEmpty() && thMasukInput.isNotEmpty()) {
                                val isSedang = selectedStatus == "Sedang Menempuh"
                                DataHolder.listPendidikan.add(
                                    ItemPendidikan(sekolahInput, jurusanInput, thMasukInput, thLulusInput, isSedang)
                                )
                                sekolahInput = ""; jurusanInput = ""; thMasukInput = ""
                                selectedStatus = "Sudah Lulus"; thLulusInput = ""
                            }
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(DataHolder.listPendidikan) { item ->
                ListItem(
                    headlineContent = { Text(item.namaSekolah, fontWeight = FontWeight.Bold) },
                    supportingContent = {
                        val status = if (item.isSedangMenempuh) "Sedang Menempuh" else "Lulusan"
                        val jurusan = if(item.jurusan.isNotEmpty()) "• ${item.jurusan}" else ""
                        Text("$status $jurusan\n${item.tahunMasuk} - ${item.tahunLulus}")
                    },
                    leadingContent = { Icon(Icons.Default.School, null) },
                    trailingContent = { IconButton(onClick = { DataHolder.listPendidikan.remove(item) }) { Icon(Icons.Default.Delete, null, tint = Color.Red) } },
                    modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        MainButton(
            text = "Lanjut ke Pengalaman →",
            onClick = onNext
        )
    }
}

// ================= STEP 3: PENGALAMAN =================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StepPengalaman(onSimpan: () -> Unit) {
    var ptInput by remember { mutableStateOf("") }
    var descInput by remember { mutableStateOf("") }
    var tglMasuk by remember { mutableStateOf("") }
    var tglKeluar by remember { mutableStateOf("") }
    var isMasihBekerja by remember { mutableStateOf(false) }
    var showMonthPicker by remember { mutableStateOf(false) }
    var pickDateFor by remember { mutableStateOf("") }

    if (showMonthPicker) {
        MonthYearPickerDialog(
            onDismiss = { showMonthPicker = false },
            onConfirm = { result ->
                if (pickDateFor == "MASUK") tglMasuk = result else tglKeluar = result
                showMonthPicker = false
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Text("Pengalaman Kerja", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
            Column(modifier = Modifier.padding(16.dp)) {
                InputForm("Nama Perusahaan", ptInput, { ptInput = it })
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = tglMasuk, onValueChange = {}, label = { Text("Bulan Masuk") }, modifier = Modifier.weight(1f).clickable { pickDateFor = "MASUK"; showMonthPicker = true }, enabled = false, readOnly = true, colors = OutlinedTextFieldDefaults.colors(disabledTextColor = Color.Black, disabledBorderColor = Color.Gray, disabledLabelColor = Color.Black))
                    OutlinedTextField(value = if (isMasihBekerja) "Sekarang" else tglKeluar, onValueChange = {}, label = { Text("Bulan Keluar") }, modifier = Modifier.weight(1f).clickable { if (!isMasihBekerja) { pickDateFor = "KELUAR"; showMonthPicker = true } }, enabled = false, readOnly = true, colors = OutlinedTextFieldDefaults.colors(disabledTextColor = Color.Black, disabledBorderColor = Color.Gray, disabledLabelColor = Color.Black))
                }
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 8.dp)) {
                    Checkbox(checked = isMasihBekerja, onCheckedChange = { isMasihBekerja = it })
                    Text("Masih bekerja di sini")
                }
                InputForm("Posisi & Deskripsi", descInput, { descInput = it }, isMultiLine = true)

                Box(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), contentAlignment = Alignment.CenterEnd) {
                    SmallAddButton(
                        onClick = {
                            if (ptInput.isNotEmpty() && tglMasuk.isNotEmpty()) {
                                DataHolder.listPengalaman.add(ItemPengalaman(ptInput, tglMasuk, if(isMasihBekerja) "Sekarang" else tglKeluar, isMasihBekerja, descInput))
                                ptInput = ""; tglMasuk = ""; tglKeluar = ""; descInput = ""; isMasihBekerja = false
                            }
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(DataHolder.listPengalaman) { item ->
                ListItem(headlineContent = { Text(item.namaPerusahaan, fontWeight = FontWeight.Bold) }, supportingContent = { val durasi = if(item.isMasihBekerja) "${item.tglMasuk} - Sekarang" else "${item.tglMasuk} - ${item.tglKeluar}"; Text("$durasi\n${item.deskripsi}", maxLines = 2) }, leadingContent = { Icon(Icons.Default.Work, null) }, trailingContent = { IconButton(onClick = { DataHolder.listPengalaman.remove(item) }) { Icon(Icons.Default.Delete, null, tint = Color.Red) } }, modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray, RoundedCornerShape(8.dp)))
                Spacer(modifier = Modifier.height(8.dp))
            }
        }


        MainButton(
            text = "Simpan & Lihat CV",
            onClick = onSimpan
        )
    }
}

// ================= KOMPONEN CUSTOM & HELPERS =================
@Composable
fun MonthYearPickerDialog(onDismiss: () -> Unit, onConfirm: (String) -> Unit) {
    var year by remember { mutableIntStateOf(Calendar.getInstance().get(Calendar.YEAR)) }
    val months = listOf("Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "September", "Oktober", "November", "Desember")
    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Pilih Bulan & Tahun", fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.padding(bottom = 16.dp))
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 16.dp)) {
                    IconButton(onClick = { year-- }) { Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, null) }
                    Text(text = year.toString(), fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 16.dp))
                    IconButton(onClick = { year++ }) { Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null) }
                }
                LazyVerticalGrid(columns = GridCells.Fixed(3), modifier = Modifier.height(200.dp), verticalArrangement = Arrangement.spacedBy(8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(months.size) { index ->
                        val monthName = months[index]
                        Box(modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.primaryContainer).clickable { onConfirm("$monthName $year") }.padding(vertical = 12.dp), contentAlignment = Alignment.Center) {
                            Text(monthName.take(3), fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        }
                    }
                }
                TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) { Text("Batal") }
            }
        }
    }
}

@Composable
fun InputForm(label: String, value: String, onValueChange: (String) -> Unit, keyboardType: KeyboardType = KeyboardType.Text, isMultiLine: Boolean = false) {
    OutlinedTextField(value = value, onValueChange = onValueChange, label = { Text(label) }, modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp), keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = ImeAction.Next), minLines = if (isMultiLine) 3 else 1, maxLines = if (isMultiLine) 5 else 1)
}