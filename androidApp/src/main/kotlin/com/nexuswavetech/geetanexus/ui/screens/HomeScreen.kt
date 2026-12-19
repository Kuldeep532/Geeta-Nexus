package com.nexuswavetech.geetanexus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.nexuswavetech.geetanexus.AppConfig
import com.nexuswavetech.geetanexus.domain.models.Verse
import com.nexuswavetech.geetanexus.ui.navigation.Screen
import com.nexuswavetech.geetanexus.ui.viewmodel.HomeViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    homeViewModel: HomeViewModel = koinViewModel()
) {
    val dailyVerse by homeViewModel.dailyVerse.collectAsState()
    var showInfoMenu by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("भगवद्गीता", fontWeight = FontWeight.Bold)
                        Text(
                            AppConfig.APP_NAME,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { navController.navigate(Screen.Search.route) },
                        modifier = Modifier.semantics { contentDescription = "श्लोक खोजें" }
                    ) { Icon(Icons.Default.Search, contentDescription = null) }
                    Box {
                        IconButton(
                            onClick = { showInfoMenu = true },
                            modifier = Modifier.semantics { contentDescription = "ऐप की आवश्यक जानकारी" }
                        ) { Icon(Icons.Default.MoreVert, contentDescription = null) }
                        DropdownMenu(
                            expanded = showInfoMenu,
                            onDismissRequest = { showInfoMenu = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("गोपनीयता नीति") },
                                onClick = {
                                    showInfoMenu = false
                                    navController.navigate(Screen.Privacy.route)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("सेवा की शर्तें") },
                                onClick = {
                                    showInfoMenu = false
                                    navController.navigate(Screen.Terms.route)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("ऐप के बारे में") },
                                onClick = {
                                    showInfoMenu = false
                                    navController.navigate(Screen.About.route)
                                }
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    "श्रीमद्भगवद्गीता",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "700 श्लोक और 18 अध्यायों का अध्ययन शुरू करें।",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            item {
                ElevatedCard(
                    onClick = { navController.navigate(Screen.Chapters.route) },
                    modifier = Modifier.fillMaxWidth().semantics {
                        contentDescription = "भगवद्गीता के सभी 18 अध्याय खोलें"
                    },
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("अध्याय पढ़ें", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                        Text("अपनी पसंद का अध्याय चुनें और श्लोक पढ़ें।", style = MaterialTheme.typography.bodyMedium)
                        Text("सभी 18 अध्याय", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
            item {
                ElevatedCard(
                    onClick = { navController.navigate(Screen.AudioChapters.route) },
                    modifier = Modifier.fillMaxWidth().semantics {
                        contentDescription = "भगवद्गीता के अध्यायों का ऑडियो सुनें"
                    },
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Headphones, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("ऑडियो अध्याय", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                        Text("18 अध्यायों के उपलब्ध ऑडियो खोजें और सुनें।", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            item {
                Text("आज का श्लोक", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                DailyVerseCard(verse = dailyVerse, onClick = {
                    dailyVerse?.let {
                        navController.navigate(Screen.VerseReader.route(it.chapterNumber, it.verseNumber))
                    }
                })
            }
            item {
                Text("आपकी पढ़ाई", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = { navController.navigate(Screen.ReadingHistory.route) },
                        modifier = Modifier.fillMaxWidth().semantics { contentDescription = "पिछली बार पढ़ा गया श्लोक खोलें" }
                    ) {
                        Icon(Icons.Default.History, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("पढ़ना जारी रखें")
                    }
                    OutlinedButton(
                        onClick = { navController.navigate(Screen.Bookmarks.route) },
                        modifier = Modifier.fillMaxWidth().semantics { contentDescription = "सहेजे गए श्लोक खोलें" }
                    ) {
                        Icon(Icons.Default.Bookmark, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("सहेजे गए श्लोक")
                    }
                    OutlinedButton(
                        onClick = { navController.navigate(Screen.Search.route) },
                        modifier = Modifier.fillMaxWidth().semantics { contentDescription = "सभी श्लोकों में खोजें" }
                    ) {
                        Icon(Icons.Default.Search, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("श्लोक खोजें")
                    }
                }
            }
        }
    }
}

@Composable
private fun DailyVerseCard(verse: Verse?, onClick: () -> Unit) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth().semantics {
            contentDescription = "आज का श्लोक। पूरा पढ़ने के लिए खोलें।"
        },
        shape = RoundedCornerShape(18.dp),
        onClick = onClick
    ) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            if (verse == null) {
                CircularProgressIndicator()
                Text("श्लोक लोड हो रहा है…", style = MaterialTheme.typography.bodyMedium)
            } else {
                Text(
                    "अध्याय ${verse.chapterNumber}, श्लोक ${verse.verseNumber}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(verse.text, style = MaterialTheme.typography.bodyLarge)
                Text(
                    verse.translation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text("पूरा श्लोक पढ़ें", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
