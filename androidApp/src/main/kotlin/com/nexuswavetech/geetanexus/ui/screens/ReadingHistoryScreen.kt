package com.nexuswavetech.geetanexus.ui.screens

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.nexuswavetech.geetanexus.ui.navigation.Screen

private const val HISTORY_PREFS = "gita_reading_history"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingHistoryScreen(navController: NavController) {
    val context = LocalContext.current
    val preferences = remember(context) {
        context.getSharedPreferences(HISTORY_PREFS, Context.MODE_PRIVATE)
    }
    val chapter = preferences.getInt("last_chapter", 0)
    val verse = preferences.getInt("last_verse", 0)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("पढ़ना जारी रखें", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier.semantics { contentDescription = "वापस जाएँ" }
                    ) { Icon(Icons.Default.ArrowBack, contentDescription = null) }
                }
            )
        }
    ) { padding ->
        Box(
            Modifier.fillMaxSize().padding(padding).padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            if (chapter > 0 && verse > 0) {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        navController.navigate(Screen.VerseReader.route(chapter, verse))
                    }
                ) {
                    Column(
                        Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Default.History, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("पिछली बार पढ़ा गया श्लोक", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "अध्याय $chapter, श्लोक $verse",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text("यहीं से पढ़ना जारी रखें", color = MaterialTheme.colorScheme.primary)
                    }
                }
            } else {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.History, contentDescription = null, modifier = Modifier.size(48.dp))
                    Spacer(Modifier.height(12.dp))
                    Text("आपने अभी कोई श्लोक नहीं पढ़ा है।", style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { navController.navigate(Screen.Chapters.route) }) {
                        Text("अध्याय चुनें")
                    }
                }
            }
        }
    }
}
