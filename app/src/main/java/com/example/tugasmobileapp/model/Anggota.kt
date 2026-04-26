package com.example.tugasmobileapp.model

import com.example.tugasmobileapp.R

data class Anggota(
    val nama: String,
    val nim: String,
    val fotoRes: Int,
    val peran: String,
    val deskripsi: String,
    val keahlian: List<String>,
    val hobi: String
)

val daftarAnggota = listOf(
    Anggota(
        nama = "Syakira Abigail",
        nim = "0102030405",
        fotoRes = R.drawable.foto1, // Pastikan file foto1 ada di res/drawable
        peran = "Full Stack & AI Developer",
        deskripsi = "Mahasiswa Informatika UAI semester akhir yang berfokus pada pengembangan solusi digital berbasis AI dan arsitektur Clean Code. Memiliki antusiasme tinggi dalam membangun aplikasi mobile yang skalabel.",
        keahlian = listOf("Kotlin", "Jetpack Compose", "Python", "Next.js", "Git"),
        hobi = "Coding, Riset Teknologi, dan Fotografi"
    ),
    Anggota(
        nama = "Dimas Pratama",
        nim = "0102030406",
        fotoRes = R.drawable.foto2,
        peran = "UI/UX Specialist",
        deskripsi = "Berfokus pada menciptakan pengalaman pengguna yang intuitif melalui desain yang modern. Berpengalaman dalam prototyping menggunakan Figma dan implementasi sistem desain ke dalam kode.",
        keahlian = listOf("Figma", "Material Design 3", "Adobe XD", "Prototyping", "User Research"),
        hobi = "Desain Grafis, Gaming, dan Koleksi Vinyl"
    ),
    Anggota(
        nama = "Ahmad Rifai",
        nim = "0102030407",
        fotoRes = R.drawable.foto3,
        peran = "Mobile & Security Specialist",
        deskripsi = "Sangat tertarik pada keamanan informasi dan optimasi performa aplikasi mobile. Sering melakukan eksplorasi pada algoritma kriptografi dan manajemen state yang efisien.",
        keahlian = listOf("Flutter", "Dart", "Cybersecurity", "Firebase", "SQL"),
        hobi = "Catur, Membaca Buku Teknik, dan Olahraga"
    )
)