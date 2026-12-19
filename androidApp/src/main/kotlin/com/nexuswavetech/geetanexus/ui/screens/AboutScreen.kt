package com.nexuswavetech.geetanexus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.nexuswavetech.geetanexus.AppConfig
import com.nexuswavetech.geetanexus.ui.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {
    val uriHandler = LocalUriHandler.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ऐप के बारे में", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "वापस जाएँ")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Default.MenuBook, contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
                        Text("Geeta Nexus", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Text("संस्करण ${AppConfig.APP_VERSION}", style = MaterialTheme.typography.labelMedium)
                        Text(
                            "श्रीमद्भगवद्गीता के अध्ययन, श्लोकों को समझने और आध्यात्मिक अभ्यास के लिए बनाया गया एक सरल ऐप।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            item {
                InfoCard(
                    icon = Icons.Default.Favorite,
                    title = "हमारा उद्देश्य",
                    body = "Geeta Nexus का उद्देश्य श्रीमद्भगवद्गीता के सभी 18 अध्यायों और 700 श्लोकों को सरल तरीके से पढ़ने, समझने और सुनने में मदद करना है। ऐप में अध्यायवार ऑडियो, श्लोक खोज, सहेजे गए श्लोक और मंत्र जाप जैसी सुविधाएँ उपलब्ध हैं।"
                )
            }
            item {
                ElevatedCard(shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Text("मुख्य सुविधाएँ", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        FeatureRow(Icons.Default.MenuBook, "भगवद्गीता", "18 अध्याय और 700 श्लोक।")
                        FeatureRow(Icons.Default.Headphones, "ऑडियो अध्याय", "उपलब्ध भाषाओं में अध्यायवार ऑडियो।")
                        FeatureRow(Icons.Default.Search, "श्लोक खोजें", "श्लोक और उनके अर्थ खोजें।")
                        FeatureRow(Icons.Default.Bookmark, "सहेजे गए श्लोक", "ज़रूरी श्लोक बाद में पढ़ने के लिए रखें।")
                        FeatureRow(Icons.Default.History, "पढ़ना जारी रखें", "पिछली बार पढ़े गए स्थान से शुरू करें।")
                        FeatureRow(Icons.Default.SelfImprovement, "मंत्र जाप", "मंत्र चुनें और जाप की संख्या गिनें।")
                    }
                }
            }
            item {
                InfoCard(
                    icon = Icons.Default.Person,
                    title = "निर्माता",
                    body = "Developed by ${AppConfig.DEVELOPER_NAME}"
                )
            }
            item {
                ElevatedCard(shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("वेबसाइट", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("हमारी वेबसाइट और अन्य जानकारी देखने के लिए नीचे दिए गए लिंक को खोलें।",
                            style = MaterialTheme.typography.bodyMedium)
                        TextButton(onClick = { uriHandler.openUri(AppConfig.Social.WEBSITE) }) {
                            Icon(Icons.Default.Language, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("व्यक्तिगत वेबसाइट खोलें")
                        }
                    }
                }
            }
            item {
                ElevatedCard(shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("सोशल मीडिया", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("अपडेट और जानकारी के लिए सोशल मीडिया पर जुड़ें।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        SocialLink("Instagram", AppConfig.Social.INSTAGRAM) { uriHandler.openUri(AppConfig.Social.INSTAGRAM) }
                        SocialLink("Facebook", AppConfig.Social.FACEBOOK) { uriHandler.openUri(AppConfig.Social.FACEBOOK) }
                        SocialLink("WhatsApp Channel", AppConfig.Social.WHATSAPP_CHANNEL) { uriHandler.openUri(AppConfig.Social.WHATSAPP_CHANNEL) }
                        SocialLink("LinkedIn", AppConfig.Social.LINKEDIN) { uriHandler.openUri(AppConfig.Social.LINKEDIN) }
                        SocialLink("X", AppConfig.Social.X) { uriHandler.openUri(AppConfig.Social.X) }
                    }
                }
            }
            item {
                InfoCard(
                    icon = Icons.Default.Email,
                    title = "संपर्क",
                    body = "सहायता और सुझाव के लिए:\n${AppConfig.COMPANY_EMAIL}"
                )
            }
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    TextButton(onClick = { navController.navigate(Screen.Privacy.route) }) { Text("गोपनीयता नीति") }
                    TextButton(onClick = { navController.navigate(Screen.Terms.route) }) { Text("सेवा की शर्तें") }
                }
            }
        }
    }
}

@Composable
private fun SocialLink(label: String, url: String, onClick: () -> Unit) {
    TextButton(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Text(label, modifier = Modifier.weight(1f))
        Icon(Icons.Default.OpenInNew, contentDescription = "लिंक खोलें")
    }
}

@Composable
private fun InfoCard(icon: ImageVector, title: String, body: String) {
    ElevatedCard(shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Text(body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun FeatureRow(icon: ImageVector, title: String, description: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.Top) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
            Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
