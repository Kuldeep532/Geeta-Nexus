package com.nexuswavetech.geetanexus.ui.screens

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private const val JAPA_PREFS = "mantra_japa_preferences"
private const val COUNT_KEY = "japa_count"
private const val MANTRA_KEY = "japa_mantra"
private const val DEFAULT_MANTRA = "हरे कृष्ण हरे कृष्ण, कृष्ण कृष्ण हरे हरे, हरे राम हरे राम, राम राम हरे हरे"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MantraJapaScreen() {
    val context = LocalContext.current
    val preferences = remember(context) {
        context.getSharedPreferences(JAPA_PREFS, Context.MODE_PRIVATE)
    }
    var count by remember { mutableIntStateOf(preferences.getInt(COUNT_KEY, 0)) }
    var mantra by remember {
        mutableStateOf(preferences.getString(MANTRA_KEY, DEFAULT_MANTRA) ?: DEFAULT_MANTRA)
    }
    var showResetConfirmation by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("मंत्र जाप", fontWeight = FontWeight.Bold) })
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text("अपना मंत्र चुनें", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = mantra,
                onValueChange = {
                    mantra = it
                    preferences.edit().putString(MANTRA_KEY, it).apply()
                },
                modifier = Modifier.fillMaxWidth().semantics {
                    contentDescription = "जाप के लिए मंत्र लिखें या बदलें"
                },
                label = { Text("मंत्र") },
                minLines = 2
            )
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("आज का जाप", style = MaterialTheme.typography.titleMedium)
                    Text(
                        count.toString(),
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.semantics {
                            contentDescription = "अब तक कुल $count मंत्र जाप"
                        }
                    )
                    Text("108 जाप का लक्ष्य", style = MaterialTheme.typography.bodyMedium)
                    LinearProgressIndicator(
                        progress = { (count.coerceAtMost(108) / 108f) },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            count += 1
                            preferences.edit().putInt(COUNT_KEY, count).apply()
                        },
                        modifier = Modifier.fillMaxWidth().height(58.dp).semantics {
                            contentDescription = "एक मंत्र जाप जोड़ें"
                        },
                        enabled = mantra.isNotBlank()
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("जाप करें")
                    }
                    OutlinedButton(
                        onClick = { showResetConfirmation = true },
                        modifier = Modifier.fillMaxWidth().semantics {
                            contentDescription = "आज का जाप काउंटर रीसेट करें"
                        }
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("काउंटर रीसेट करें")
                    }
                }
            }
            Text(
                "आपका मंत्र और जाप की संख्या इसी डिवाइस पर सुरक्षित रहती है।",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    if (showResetConfirmation) {
        AlertDialog(
            onDismissRequest = { showResetConfirmation = false },
            title = { Text("काउंटर रीसेट करें?") },
            text = { Text("जाप की वर्तमान संख्या शून्य हो जाएगी।") },
            confirmButton = {
                TextButton(onClick = {
                    count = 0
                    preferences.edit().putInt(COUNT_KEY, 0).apply()
                    showResetConfirmation = false
                }) { Text("रीसेट करें") }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirmation = false }) { Text("रद्द करें") }
            }
        )
    }
}
