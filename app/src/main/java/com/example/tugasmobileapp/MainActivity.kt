package com.example.tugasmobileapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// --- IMPORT DARI PACKAGE PROYEK ---
import com.example.tugasmobileapp.model.daftarAnggota
import com.example.tugasmobileapp.navigation.Screen
import com.example.tugasmobileapp.uiux.components.FeatureButton
import com.example.tugasmobileapp.uiux.components.ProfileCard
import com.example.tugasmobileapp.uiux.components.VideoPlayer
import com.example.tugasmobileapp.uiux.screen.SmartUtilityScreen
import com.example.tugasmobileapp.uiux.screen.InteractionScreen

// --- GLOBAL SAAS TOKENS ---
val GlobalDeepDark = Color(0xFF121212)
val GlobalAccentViolet = Color(0xFF8B5CF6)
val GlobalSurfaceDark = Color(0xFF1E1E1E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = GlobalAccentViolet,
                    background = GlobalDeepDark,
                    surface = GlobalSurfaceDark
                )
            ) {
                MainLayout()
            }
        }
    }
}

@Composable
fun MainLayout() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        containerColor = GlobalDeepDark,
        bottomBar = {
            NavigationBar(
                containerColor = GlobalSurfaceDark,
                contentColor = GlobalAccentViolet,
                tonalElevation = 8.dp
            ) {
                val navItems = listOf(
                    Triple(Screen.Home.route, "Home", Icons.Default.Home),
                    Triple(Screen.Profile.route, "Profile", Icons.Default.Person),
                    Triple(Screen.Features.route, "Fitur", Icons.Default.List)
                )

                navItems.forEach { (route, label, icon) ->
                    NavigationBarItem(
                        selected = currentRoute == route,
                        onClick = {
                            navController.navigate(route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        label = { Text(label, fontSize = 12.sp) },
                        icon = { Icon(icon, contentDescription = null) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = GlobalAccentViolet,
                            selectedTextColor = GlobalAccentViolet,
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = GlobalAccentViolet.copy(alpha = 0.1f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // --- HALAMAN HOME (SAAS STYLE) ---
            composable(Screen.Home.route) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .background(GlobalDeepDark)
                ) {
                    VideoPlayer(R.raw.videomu)
                    Column(Modifier.padding(24.dp)) {
                        Text(
                            text = "Informatics Ecosystem",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Universitas Al Azhar Indonesia",
                            color = GlobalAccentViolet,
                            style = MaterialTheme.typography.labelLarge
                        )

                        Spacer(Modifier.height(24.dp))

                        Surface(
                            color = GlobalSurfaceDark,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
                        ) {
                            Column(Modifier.padding(20.dp)) {
                                Text("Tentang Aplikasi", color = Color.White, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    "Aplikasi integrasi modul Informatika yang dirancang untuk demonstrasi pengembangan mobile modern dengan Jetpack Compose dan arsitektur Clean UI.",
                                    color = Color.LightGray,
                                    style = MaterialTheme.typography.bodyMedium,
                                    lineHeight = 22.sp
                                )
                            }
                        }
                    }
                }
            }

            // --- HALAMAN PROFILE (FULL SCREEN SWIPE) ---
            composable(Screen.Profile.route) {
                val pagerState = rememberPagerState(pageCount = { daftarAnggota.size })

                Column(Modifier.fillMaxSize().background(GlobalDeepDark)) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Developer Portfolio", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Swipe to see other members", color = Color.Gray, fontSize = 12.sp)
                    }

                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        pageSpacing = 16.dp
                    ) { page ->
                        ProfileCard(daftarAnggota[page])
                    }

                    // Indicator Titik
                    Row(
                        Modifier.height(60.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(daftarAnggota.size) { iteration ->
                            val color = if (pagerState.currentPage == iteration) GlobalAccentViolet else Color.DarkGray
                            Box(modifier = Modifier.padding(4.dp).clip(CircleShape).background(color).size(8.dp))
                        }
                    }
                }
            }

            // --- HALAMAN MENU FITUR ---
            composable(Screen.Features.route) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Pilih Fitur", style = MaterialTheme.typography.headlineLarge, color = Color.White, fontWeight = FontWeight.ExtraBold, modifier = Modifier.align(Alignment.CenterHorizontally))
                    Text("Modul interaktif & utilitas pintar", color = Color.Gray, modifier = Modifier.align(Alignment.CenterHorizontally))

                    Spacer(Modifier.height(40.dp))

                    FeatureButton("Smart Utility (Calc & Logic)") {
                        navController.navigate(Screen.SmartUtility.route)
                    }

                    FeatureButton("Interactive Zone (Quiz & Pooling)") {
                        navController.navigate(Screen.Interaction.route)
                    }
                }
            }

            // --- ROUTES KE SCREEN TERPISAH ---
            composable(Screen.SmartUtility.route) { SmartUtilityScreen(navController) }
            composable(Screen.Interaction.route) { InteractionScreen(navController) }
        }
    }
}