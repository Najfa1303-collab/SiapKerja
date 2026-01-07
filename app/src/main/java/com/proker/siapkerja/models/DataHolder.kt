package com.proker.siapkerja.models

import android.net.Uri
import androidx.compose.runtime.mutableStateListOf

// Model Pendidikan Baru (Ada Jurusan)
data class ItemPendidikan(
    val namaSekolah: String,
    val jurusan: String, // Baru: Jurusan (Opsional)
    val tahunMasuk: String,
    val tahunLulus: String,
    val isSedangMenempuh: Boolean // True = Sedang Kuliah, False = Lulus
)

// Model Pengalaman (Tetap sama)
data class ItemPengalaman(
    val namaPerusahaan: String,
    val tglMasuk: String,
    val tglKeluar: String,
    val isMasihBekerja: Boolean,
    val deskripsi: String
)

object DataHolder {
    // DATA DIRI
    var nama: String = ""
    var tempatLahir: String = ""
    var tanggalLahir: String = ""
    var email: String = ""
    var telepon: String = ""
    var alamat: String = ""
    var deskripsiDiri: String = ""
    var keahlian: String = ""
    var fotoUri: Uri? = null

    // LIST
    var listPendidikan = mutableStateListOf<ItemPendidikan>()
    var listPengalaman = mutableStateListOf<ItemPengalaman>()

    var templateId: Int = 1
}