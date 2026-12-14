package com.nexuswavetech.geetanexus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.nexuswavetech.geetanexus.ui.navigation.Screen
import com.nexuswavetech.geetanexus.ui.viewmodel.HomeViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountScreen(
    navController: NavController,
    viewModel: HomeViewModel = koinViewModel()
) {
    val user by viewModel.currentUser.collectAsState()

    LaunchedEffect(Unit) { viewModel.loadUser() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("खाता", fontWeight = FontWeight.Bold) },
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
            if (user == null) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Icon(Icons.Default.AccountCircle, contentDescription = null, modifier = Modifier.size(56.dp))
                    Text("अपने श्लोक और पढ़ने की प्रगति सुरक्षित रखें।", style = MaterialTheme.typography.bodyLarge)
                    Button(
                        onClick = { navController.navigate(Screen.Auth.route) },
                        modifier = Modifier.fillMaxWidth().semantics {
                            contentDescription = "साइन इन करें या नया खाता बनाएँ"
                        }
                    ) { Text("साइन इन / खाता बनाएँ") }
                    TextButton(onClick = { navController.popBackStack() }) {
                        Text("बिना साइन इन जारी रखें")
                    }
                }
            } else {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.AccountCircle, contentDescription = null, modifier = Modifier.size(56.dp))
                    Text(user?.displayName.orEmpty(), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Text(user?.email.orEmpty(), style = MaterialTheme.typography.bodyMedium)
                    OutlinedButton(
                        onClick = { viewModel.signOut() },
                        modifier = Modifier.fillMaxWidth().semantics { contentDescription = "खाते से साइन आउट करें" }
                    ) {
                        Icon(Icons.Default.Logout, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("साइन आउट")
                    }
                }
            }
        }
    }
}
