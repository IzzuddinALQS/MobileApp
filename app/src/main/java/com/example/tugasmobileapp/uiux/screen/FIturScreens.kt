package com.example.tugasmobileapp.uiux.screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlin.collections.set

@Composable
fun KalkulatorScreen(navController: NavController) {
    var a by remember { mutableStateOf("") }
    var b by remember { mutableStateOf("") }
    var hasil by remember { mutableStateOf("0") }
    Column(Modifier.padding(20.dp)) {
        TextButton(onClick = { navController.popBackStack() }) { Text("← Kembali") }
        Text("Kalkulator Sederhana", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(value = a, onValueChange = { a = it }, label = { Text("Angka 1") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = b, onValueChange = { b = it }, label = { Text("Angka 2") }, modifier = Modifier.fillMaxWidth())
        Row(Modifier.fillMaxWidth().padding(vertical = 16.dp), Arrangement.SpaceEvenly) {
            Button(onClick = { hasil = ((a.toDoubleOrNull() ?: 0.0) + (b.toDoubleOrNull() ?: 0.0)).toString() }) { Text("+") }
            Button(onClick = { hasil = ((a.toDoubleOrNull() ?: 0.0) - (b.toDoubleOrNull() ?: 0.0)).toString() }) { Text("-") }
            Button(onClick = { hasil = ((a.toDoubleOrNull() ?: 0.0) * (a.toDoubleOrNull() ?: 0.0)).toString() }) { Text("x") }
            Button(onClick = { hasil = ((a.toDoubleOrNull() ?: 0.0) / (b.toDoubleOrNull() ?: 1.0)).toString() }) { Text("/") }
        }
        Text("Hasil: $hasil", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.primary)
    }
}


@Composable
fun PoolingScreen(navController: NavController) {
    val votes = remember { mutableStateMapOf("Badminton" to 2, "Catur" to 1, "Lari" to 3) }
    val total = votes.values.sum().coerceAtLeast(1)

    Column(Modifier.padding(20.dp)) {
        TextButton(onClick = { navController.popBackStack() }) { Text("← Kembali") }
        Text("Pooling Hobi", style = MaterialTheme.typography.headlineSmall)
        votes.keys.forEach { hobby ->
            val progress = votes[hobby]!!.toFloat() / total
            Column(Modifier.padding(vertical = 8.dp)) {
                Text(hobby)
                LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape))
                Button(onClick = { votes[hobby] = votes[hobby]!! + 1 }, Modifier.align(Alignment.End)) { Text("Vote") }
            }
        }
    }
}


@Composable
fun QuizScreen(navController: NavController) {
    val context = LocalContext.current

    // State Soal 1 (Radio Button - Pilihan Tunggal)
    val options = listOf("Kotlin", "Java", "Python")
    var selected by remember { mutableStateOf("") }

    // State Soal 2 (Checkbox - Pilihan Ganda)
    // Jawaban benar: React dan Flutter
    val checkOptions = listOf("React", "Flutter", "Laravel", "Django")
    val selectedChecks = remember { mutableStateListOf<String>() }

    Column(Modifier.padding(20.dp).verticalScroll(rememberScrollState())) {
        TextButton(onClick = { navController.popBackStack() }) { Text("← Kembali") }
        Text("Quiz Pengetahuan", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        // --- SOAL 1: RADIO BUTTON ---
        Text("1. Bahasa apa yang digunakan Jetpack Compose?", style = MaterialTheme.typography.titleMedium)
        options.forEach { text ->
            val isSelected = text == selected
            Row(Modifier.fillMaxWidth().padding(vertical = 4.dp)
                .clip(MaterialTheme.shapes.medium)
                .background(if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent)
                .selectable(selected = isSelected, onClick = {
                    selected = text
                    Toast.makeText(context, if(text == "Kotlin") "Soal 1: Tepat!" else "Soal 1: Salah", Toast.LENGTH_SHORT).show()
                }).padding(12.dp), verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(selected = isSelected, onClick = null)
                Text(text, Modifier.padding(start = 12.dp))
            }
        }

        HorizontalDivider(Modifier.padding(vertical = 24.dp))

        // --- SOAL 2: CHECKBOX ---
        val checkOptions = listOf("React", "Flutter", "Laravel", "Django")
        val selectedChecks = remember { mutableStateListOf<String>() }
        Text("2. Mana yang merupakan Framework UI Mobile/Web? (Pilih Benar)", style = MaterialTheme.typography.titleMedium)
        checkOptions.forEach { text ->
            val isChecked = selectedChecks.contains(text)
            Row(
                Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(if (isChecked) MaterialTheme.colorScheme.secondaryContainer else Color.Transparent)
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = isChecked,
                    onCheckedChange = { checked ->
                        if (checked) {
                            selectedChecks.add(text)
                            // Logika Cek: Jawaban benar adalah React & Flutter
                            if (text == "React" || text == "Flutter") {
                                Toast.makeText(context, "$text: Benar!", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, "$text: Salah!", Toast.LENGTH_SHORT).show()
                            }
                        } else {
                            selectedChecks.remove(text)
                        }
                    }
                )
                Text(text, Modifier.padding(start = 8.dp))
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}