package com.example.tugasmobileapp.uiux.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// --- GLOBAL STYLES ---
val AccentColor = Color(0xFF8B5CF6)
val GlassBackground = Color.White.copy(alpha = 0.05f)
val GlassBorder = Color.White.copy(alpha = 0.1f)
val GlobalRadius = 12.dp

@Composable
fun SmartUtilityScreen(navController: NavController) {
    var inputA by remember { mutableStateOf("") }
    var inputB by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("0") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212)) // Dark Base
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        TextButton(onClick = { navController.popBackStack() }) {
            Text("← Kembali", color = AccentColor)
        }

        Text(
            text = "Smart Utility",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
        Text("Tools pintar untuk produktivitas harian.", color = Color.Gray, fontSize = 14.sp)

        Spacer(modifier = Modifier.height(24.dp))

        // --- INPUT SECTION (Glassmorphism) ---
        GlassCard {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = inputA,
                    onValueChange = { inputA = it },
                    label = { Text("Angka Pertama", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = GlassBorder,
                        focusedBorderColor = AccentColor,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(GlobalRadius)
                )
                OutlinedTextField(
                    value = inputB,
                    onValueChange = { inputB = it },
                    label = { Text("Angka Kedua / % Diskon", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = GlassBorder,
                        focusedBorderColor = AccentColor,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(GlobalRadius)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- CALCULATION SECTION ---
        Text("Arithmetic Operations", color = Color.White, style = MaterialTheme.typography.titleSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val a = inputA.toDoubleOrNull() ?: 0.0
            val b = inputB.toDoubleOrNull() ?: 0.0

            UtilityButton("+", Modifier.weight(1f)) { result = (a + b).toString() }
            UtilityButton("-", Modifier.weight(1f)) { result = (a - b).toString() }
            UtilityButton("×", Modifier.weight(1f)) { result = (a * b).toString() }
            UtilityButton("÷", Modifier.weight(1f)) { result = (if(b != 0.0) a / b else "Err").toString() }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- ADVANCED TOOLS (Max, Min, Discount) ---
        Text("Advanced Logic", color = Color.White, style = MaterialTheme.typography.titleSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val a = inputA.toDoubleOrNull() ?: 0.0
            val b = inputB.toDoubleOrNull() ?: 0.0

            UtilityButton("MAX", Modifier.weight(1f)) { result = maxOf(a, b).toString() }
            UtilityButton("MIN", Modifier.weight(1f)) { result = minOf(a, b).toString() }
            UtilityButton("% OFF", Modifier.weight(1f)) {
                result = (a - (a * (b / 100))).toString()
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- RESULT DISPLAY ---
        GlassCard {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text("RESULT", color = AccentColor, style = MaterialTheme.typography.labelSmall)
                Text(
                    text = result,
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun GlassCard(content: @Composable () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = GlassBackground,
        shape = RoundedCornerShape(GlobalRadius),
        border = BorderStroke(1.dp, GlassBorder)
    ) {
        Box(Modifier.padding(20.dp)) { content() }
    }
}

@Composable
fun UtilityButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier.height(50.dp),
        shape = RoundedCornerShape(GlobalRadius),
        colors = ButtonDefaults.buttonColors(containerColor = AccentColor)
    ) {
        Text(text, fontWeight = FontWeight.Bold)
    }
}