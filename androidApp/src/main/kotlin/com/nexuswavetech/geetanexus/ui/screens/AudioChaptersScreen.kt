package com.nexuswavetech.geetanexus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.nexuswavetech.geetanexus.ui.viewmodel.AudioViewModel
import org.koin.androidx.compose.koinViewModel

private data class GitaAudioChapter(val number: Int, val title: String) {
    val id: String get() = "sanskrit_${number}"
    val url: String get() = "https://bhagavadgitaclass.com/wp-content/audio/Bhagavad-Gita-Recitation/Bhagavad_Gita_Recitation_in_Sanskrit_by_HG_Radha_Gopinath_Prabhu/Bhagavad_Gita_Recitation_Chapter-${number.toString().padStart(2, '0')}_in_Sanskrit_by_HG_Radha_Gopinath_Prabhu.mp3"
}

private val gitaAudioChapters = listOf(
    "अर्जुनविषादयोग", "सांख्ययोग", "कर्मयोग", "ज्ञानकर्मसंन्यासयोग",
    "कर्मसंन्यासयोग", "आत्मसंयमयोग", "ज्ञानविज्ञानयोग", "अक्षरब्रह्मयोग",
    "राजविद्याराजगुह्ययोग", "विभूतियोग", "विश्वरूपदर्शनयोग", "भक्तियोग",
    "क्षेत्रक्षेत्रज्ञविभागयोग", "गुणत्रयविभागयोग", "पुरुषोत्तमयोग",
    "दैवासुरसम्पद्विभागयोग", "श्रद्धात्रयविभागयोग", "मोक्षसंन्यासयोग"
).mapIndexed { index, title -> GitaAudioChapter(index + 1, title) }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AudioChaptersScreen(
    navController: NavController,
    audioViewModel: AudioViewModel = koinViewModel()
) {
    val uriHandler = LocalUriHandler.current
    val isPlaying by audioViewModel.isPlaying.collectAsState()
    val isBuffering by audioViewModel.isBuffering.collectAsState()
    val error by audioViewModel.error.collectAsState()
    val currentId by audioViewModel.currentId.collectAsState()
    val position by audioViewModel.position.collectAsState()
    val duration by audioViewModel.duration.collectAsState()
    var query by remember { mutableStateOf("") }
    var language by remember { mutableStateOf("संस्कृत") }
    val filtered = gitaAudioChapters.filter {
        query.isBlank() || it.number.toString().contains(query.trim()) ||
            it.title.contains(query.trim(), ignoreCase = true) ||
            "अध्याय ${it.number}".contains(query.trim(), ignoreCase = true)
    }
    val currentIndex = gitaAudioChapters.indexOfFirst { it.id == currentId }

    fun playChapter(index: Int) {
        val chapter = gitaAudioChapters[index]
        audioViewModel.playUrl(chapter.url, chapter.id)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ऑडियो अध्याय", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "वापस जाएँ")
                    }
                }
            )
        },
        bottomBar = {
            if (currentIndex >= 0) {
                Surface(tonalElevation = 4.dp) {
                    Column(Modifier.fillMaxWidth().navigationBarsPadding().padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("अध्याय ${gitaAudioChapters[currentIndex].number}: ${gitaAudioChapters[currentIndex].title}",
                            style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        if (isBuffering) LinearProgressIndicator(Modifier.fillMaxWidth())
                        else LinearProgressIndicator(
                            progress = { if (duration > 0L) (position.toFloat() / duration).coerceIn(0f, 1f) else 0f },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                            IconButton(onClick = { playChapter((currentIndex - 1).coerceAtLeast(0)) },
                                modifier = Modifier.semantics { contentDescription = "पिछला अध्याय" }) {
                                Icon(Icons.Default.SkipPrevious, contentDescription = null)
                            }
                            IconButton(onClick = { audioViewModel.skipBackward() },
                                modifier = Modifier.semantics { contentDescription = "10 सेकंड पीछे" }) {
                                Icon(Icons.Default.FastRewind, contentDescription = null)
                            }
                            IconButton(onClick = { audioViewModel.pauseResume() },
                                modifier = Modifier.semantics { contentDescription = if (isPlaying) "ऑडियो रोकें" else "ऑडियो चलाएँ" }) {
                                Icon(if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = null)
                            }
                            IconButton(onClick = { audioViewModel.skipForward() },
                                modifier = Modifier.semantics { contentDescription = "10 सेकंड आगे" }) {
                                Icon(Icons.Default.FastForward, contentDescription = null)
                            }
                            IconButton(onClick = { playChapter((currentIndex + 1).coerceAtMost(gitaAudioChapters.lastIndex)) },
                                modifier = Modifier.semantics { contentDescription = "अगला अध्याय" }) {
                                Icon(Icons.Default.SkipNext, contentDescription = null)
                            }
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            Text("भाषा चुनें", Modifier.padding(start = 16.dp, top = 12.dp, bottom = 6.dp),
                style = MaterialTheme.typography.titleSmall)
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                listOf("संस्कृत", "हिंदी", "English").forEachIndexed { index, value ->
                    SegmentedButton(
                        selected = language == value,
                        onClick = { language = value },
                        shape = SegmentedButtonDefaults.itemShape(index, 3)
                    ) { Text(value) }
                }
            }
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                label = { Text("अध्याय खोजें") },
                placeholder = { Text("अध्याय का नाम या नंबर लिखें") },
                singleLine = true
            )
            if (language == "संस्कृत") {
                Text("संस्कृत श्लोक-पाठ · HG Radha Gopinath Prabhu",
                    Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(filtered, key = { it.number }) { chapter ->
                        ElevatedCard(
                            onClick = { playChapter(chapter.number - 1) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(Modifier.fillMaxWidth().padding(16.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Icon(Icons.Default.Headphones, contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary)
                                Column(Modifier.weight(1f)) {
                                    Text("अध्याय ${chapter.number}", style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary)
                                    Text(chapter.title, style = MaterialTheme.typography.titleMedium)
                                }
                                if (currentId == chapter.id && isPlaying) {
                                    Icon(Icons.Default.Pause, contentDescription = "चल रहा है")
                                } else {
                                    Icon(Icons.Default.PlayArrow, contentDescription = "चलाएँ")
                                }
                            }
                        }
                    }
                }
            } else {
                val sourceUrl = if (language == "हिंदी")
                    "https://eternalreligion.org/bhagavad-gita-in-hindi-with-sanskrit-slokas/"
                else "https://eternalreligion.org/bhagavad-gita-in-english/"
                Text(
                    if (language == "हिंदी") "हिंदी ऑडियो के लिए अध्यायवार रिकॉर्डिंग उपलब्ध है।"
                    else "English audio recordings are available chapter by chapter.",
                    Modifier.padding(horizontal = 16.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
                Button(
                    onClick = { uriHandler.openUri(sourceUrl) },
                    modifier = Modifier.fillMaxWidth().padding(16.dp)
                ) {
                    Text(if (language == "हिंदी") "हिंदी ऑडियो स्रोत खोलें" else "Open English audio source")
                }
                Text(
                    "इस भाषा की रिकॉर्डिंग अभी बाहरी स्रोत पर सुनी जा सकती है। संस्कृत ऑडियो इस स्क्रीन में सीधे चलता है।",
                    Modifier.padding(horizontal = 16.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (error != null) {
                Text(error ?: "", Modifier.padding(16.dp), color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
