package com.example.tugasmobileapp.uiux.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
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

// Consistency: Menyamakan dengan skema warna Smart Utility
val InteractionAccent = Color(0xFF8B5CF6)
//val GlobalRadius = 12.dp

@Composable
fun InteractionScreen(navController: NavController) {
    val pagerState = rememberPagerState(pageCount = { 2 })

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212)) // Deep Dark SaaS Background
            .padding(top = 20.dp)
    ) {
        TextButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.padding(horizontal = 12.dp)
        ) { Text("← Kembali", color = InteractionAccent) }

        Text(
            text = "Interactive Zone",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Text(
            "Swipe kartu untuk berpindah fitur.",
            color = Color.Gray,
            fontSize = 14.sp,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- HORIZONTAL PAGER ---
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 24.dp),
            pageSpacing = 16.dp,
            modifier = Modifier.weight(1f)
        ) { page ->
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 10.dp),
                shape = RoundedCornerShape(GlobalRadius),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E)),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                if (page == 0) QuizContent() else PoolingContent()
            }
        }

        // Tab Indicator
        Row(
            Modifier.height(60.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(2) { iteration ->
                val color = if (pagerState.currentPage == iteration) InteractionAccent else Color.DarkGray
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .clip(CircleShape)
                        .background(color)
                        .size(if (pagerState.currentPage == iteration) 10.dp else 7.dp)
                )
            }
        }
    }
}

@Composable
fun QuizContent() {
    // State Soal 1 (Radio)
    val radioOptions = listOf("Kotlin", "Java", "Python")
    var selectedRadio by remember { mutableStateOf("") }

    // State Soal 2 (Checkbox)
    val checkOptions = listOf("React", "Flutter", "Laravel", "Django")
    val selectedChecks = remember { mutableStateListOf<String>() }

    Column(
        modifier = Modifier
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("MODERN QUIZ", color = InteractionAccent, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))

        // --- SOAL 1: RADIO BUTTON ---
        Text("1. Bahasa utama Jetpack Compose?", color = Color.White, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))

        radioOptions.forEach { text ->
            val isSelected = text == selectedRadio
            val isCorrect = text == "Kotlin"

            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clip(RoundedCornerShape(GlobalRadius))
                    // FEEDBACK INTUITIF: Hijau jika benar, Merah jika salah
                    .background(
                        when {
                            isSelected && isCorrect -> Color(0xFF2E7D32).copy(alpha = 0.3f)
                            isSelected && !isCorrect -> Color(0xFFC62828).copy(alpha = 0.3f)
                            else -> Color(0xFF2A2A2A)
                        }
                    )
                    .selectable(selected = isSelected, onClick = { selectedRadio = text })
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = isSelected,
                    onClick = null,
                    colors = RadioButtonDefaults.colors(
                        selectedColor = if (isCorrect) Color.Green else Color.Red,
                        unselectedColor = Color.Gray
                    )
                )
                Text(text, color = Color.White, modifier = Modifier.padding(start = 12.dp))
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- SOAL 2: CHECKBOX ---
        Text("2. Mana Framework UI Mobile/Web?", color = Color.White, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))

        checkOptions.forEach { text ->
            val isChecked = selectedChecks.contains(text)
            val isCorrect = text == "React" || text == "Flutter"

            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clip(RoundedCornerShape(GlobalRadius))
                    // FEEDBACK INTUITIF UNTUK CHECKBOX
                    .background(
                        if (isChecked) {
                            if (isCorrect) Color(0xFF2E7D32).copy(alpha = 0.2f)
                            else Color(0xFFC62828).copy(alpha = 0.2f)
                        } else Color(0xFF2A2A2A)
                    )
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = isChecked,
                    onCheckedChange = { checked ->
                        if (checked) selectedChecks.add(text) else selectedChecks.remove(text)
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = if (isCorrect) Color.Green else Color.Red,
                        uncheckedColor = Color.Gray
                    )
                )
                Text(text, color = Color.White, modifier = Modifier.padding(start = 12.dp))
            }
        }
    }
}

@Composable
fun PoolingContent() {
    val votes = remember { mutableStateMapOf("Badminton" to 2, "Catur" to 1, "Lari" to 3) }
    val total = votes.values.sum().coerceAtLeast(1)

    Column(Modifier.padding(20.dp)) {
        Text("LIVE POLLING", color = InteractionAccent, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Text("Hobi Terpopuler", color = Color.White, style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(24.dp))

        votes.keys.forEach { hobby ->
            val progress = votes[hobby]!!.toFloat() / total
            Column(Modifier.padding(vertical = 10.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(hobby, color = Color.White, fontWeight = FontWeight.Medium)
                    Text("${(progress * 100).toInt()}%", color = InteractionAccent, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(CircleShape),
                    color = InteractionAccent,
                    trackColor = Color(0xFF2A2A2A)
                )
                Button(
                    onClick = { votes[hobby] = votes[hobby]!! + 1 },
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(top = 10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF333333)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Vote", fontSize = 12.sp, color = Color.White)
                }
            }
        }
    }
}