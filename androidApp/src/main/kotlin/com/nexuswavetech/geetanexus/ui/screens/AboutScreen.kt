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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.nexuswavetech.geetanexus.AppConfig
import com.nexuswavetech.geetanexus.ui.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {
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
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Default.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(48.dp)
                        )
                        Text(AppConfig.APP_NAME, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Text("संस्करण ${AppConfig.APP_VERSION}", style = MaterialTheme.typography.labelMedium)
                        Text(
                            "भगवद्गीता के अध्ययन और मंत्र जाप के लिए एक सरल ऐप।",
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
                    body = "Gita Nexus का उद्देश्य श्रीमद्भगवद्गीता के 18 अध्यायों और 700 श्लोकों को पढ़ना और समझना आसान बनाना है। ऐप में मंत्र जाप की सुविधा भी उपलब्ध है।"
                )
            }
            item {
                ElevatedCard(shape = RoundedCornerShape(18.dp)) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text("मुख्य सुविधाएँ", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        FeatureRow(Icons.Default.MenuBook, "भगवद्गीता", "18 अध्याय, 700 श्लोक और उपलब्ध अनुवाद।")
                        FeatureRow(Icons.Default.Search, "श्लोक खोजें", "संस्कृत श्लोक और उनके अर्थ खोजें।")
                        FeatureRow(Icons.Default.Bookmark, "सहेजे गए श्लोक", "ज़रूरी श्लोकों को बाद में पढ़ने के लिए सुरक्षित रखें।")
                        FeatureRow(Icons.Default.History, "पढ़ना जारी रखें", "पिछली बार खोले गए श्लोक से दोबारा शुरू करें।")
                        FeatureRow(Icons.Default.SelfImprovement, "मंत्र जाप", "अपना मंत्र चुनें और जाप की संख्या सुरक्षित रखें।")
                        FeatureRow(Icons.Default.RecordVoiceOver, "श्लोक सुनें", "जहाँ उपलब्ध हो, वहाँ श्लोक का ऑडियो सुनें।")
                    }
                }
            }
            item {
                InfoCard(
                    icon = Icons.Default.Business,
                    title = "ऐप संचालन",
                    body = "संचालन: ${AppConfig.COMPANY_NAME}\nविकास: ${AppConfig.DEVELOPER_NAME}"
                )
            }
            item {
                InfoCard(
                    icon = Icons.Default.Email,
                    title = "संपर्क",
                    body = "सहायता और सुझाव के लिए:\n${AppConfig.COMPANY_EMAIL}"
                )
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    TextButton(onClick = { navController.navigate(Screen.Privacy.route) }) {
                        Text("गोपनीयता नीति")
                    }
                    TextButton(onClick = { navController.navigate(Screen.Terms.route) }) {
                        Text("सेवा की शर्तें")
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoCard(icon: ImageVector, title: String, body: String) {
    ElevatedCard(shape = RoundedCornerShape(18.dp)) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Text(body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun FeatureRow(icon: ImageVector, title: String, description: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
            Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
