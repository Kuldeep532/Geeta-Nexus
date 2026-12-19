package com.nexuswavetech.geetanexus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.nexuswavetech.geetanexus.AppConfig

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("सेवा की शर्तें", fontWeight = FontWeight.Bold) },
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
                Text(
                    "प्रभावी तारीख: दिसंबर 2026",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            termsSection(
                "1. शर्तों की स्वीकृति",
                "${AppConfig.APP_NAME} का उपयोग करके आप इन सेवा शर्तों से सहमत होते हैं। यदि आप इन शर्तों से सहमत नहीं हैं, तो कृपया ऐप का उपयोग न करें। ऐप का विकास ${AppConfig.DEVELOPER_NAME} ने किया है।"
            )
            termsSection(
                "2. ऐप की सुविधाएँ",
                "ऐप में भगवद्गीता के अध्याय और श्लोक पढ़ना, श्लोक खोजना, पसंदीदा श्लोक सहेजना, पिछली पढ़ाई जारी रखना और मंत्र जाप काउंटर का उपयोग करना शामिल है। जहाँ उपलब्ध हो, श्लोक का ऑडियो भी चलाया जा सकता है।"
            )
            termsSection(
                "3. उचित उपयोग",
                "आप ऐप का उपयोग कानून के अनुरूप और दूसरों के अधिकारों का सम्मान करते हुए करेंगे। ऐप की सुरक्षा को नुकसान पहुँचाने, सेवा में बाधा डालने या अनधिकृत तरीके से डेटा प्राप्त करने का प्रयास न करें।"
            )
            termsSection(
                "4. सामग्री और अधिकार",
                "भगवद्गीता के मूल श्लोक पारंपरिक सार्वजनिक धार्मिक साहित्य का हिस्सा हैं। ऐप में उपलब्ध डेटा, अनुवाद और अन्य सामग्री संबंधित स्रोतों की लागू शर्तों के अधीन हो सकती है। ऐप के नाम, डिज़ाइन और सॉफ़्टवेयर अधिकार उनके संबंधित अधिकारधारकों के पास सुरक्षित हैं।"
            )
            termsSection(
                "5. आध्यात्मिक जानकारी",
                "ऐप पढ़ने और व्यक्तिगत अध्ययन में सहायता के लिए है। इसमें उपलब्ध अनुवाद या व्याख्या को किसी योग्य शिक्षक, आचार्य या विद्वान के मार्गदर्शन का विकल्प न मानें। महत्वपूर्ण आध्यात्मिक निर्णय सोच-समझकर लें।"
            )
            termsSection(
                "6. ऑडियो सुविधा",
                "ऑडियो सुविधा इंटरनेट और संबंधित बाहरी सेवा की उपलब्धता पर निर्भर हो सकती है। ऑडियो की गुणवत्ता और उपलब्धता समय के साथ बदल सकती है।"
            )
            termsSection(
                "7. उपलब्धता और बदलाव",
                "ऐप की सुविधाएँ समय-समय पर बदली, सुधारी या हटाई जा सकती हैं। हम सेवा को उपलब्ध रखने का उचित प्रयास करते हैं, लेकिन बिना रुकावट उपलब्धता की गारंटी नहीं देते।"
            )
            termsSection(
                "8. दायित्व की सीमा",
                "ऐप उपलब्ध सामग्री और सुविधाओं के आधार पर प्रदान किया जाता है। सेवा में अस्थायी रुकावट, बाहरी डेटा स्रोत की अनुपलब्धता या डिवाइस की समस्या से होने वाली हानि के लिए लागू कानून की सीमा के भीतर हमारी जिम्मेदारी सीमित रहेगी।"
            )
            termsSection(
                "9. लागू कानून",
                "इन शर्तों पर भारत के लागू कानून लागू होंगे। किसी विवाद का समाधान भारत के सक्षम न्यायालयों के अधिकार क्षेत्र में होगा।"
            )
            termsSection(
                "10. संपर्क",
                "Developed by ${AppConfig.DEVELOPER_NAME}\nईमेल: ${AppConfig.COMPANY_EMAIL}\nवेबसाइट: ${AppConfig.Social.WEBSITE}"
            )
        }
    }
}

private fun LazyListScope.termsSection(title: String, body: String) {
    item {
        ElevatedCard(shape = RoundedCornerShape(16.dp)) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(
                    body,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 22.sp
                )
            }
        }
    }
}
