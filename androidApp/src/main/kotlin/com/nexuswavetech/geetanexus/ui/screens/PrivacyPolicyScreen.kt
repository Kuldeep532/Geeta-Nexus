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
fun PrivacyPolicyScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("गोपनीयता नीति", fontWeight = FontWeight.Bold) },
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
                    "अंतिम अपडेट: दिसंबर 2026",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            privacySection(
                "1. परिचय",
                "${AppConfig.COMPANY_NAME} ${AppConfig.APP_NAME} का संचालन करता है। यह नीति बताती है कि ऐप का उपयोग करते समय कौन-सी जानकारी आपके डिवाइस पर रखी जाती है और किन सेवाओं से संपर्क किया जाता है।"
            )
            privacySection(
                "2. डिवाइस पर सुरक्षित जानकारी",
                "ऐप आपकी चुनी हुई मंत्र पंक्ति और जाप की संख्या, पिछली बार खोला गया श्लोक तथा बिना साइन इन किए सहेजे गए श्लोक आपके डिवाइस पर रख सकता है। यह जानकारी ऐप की पढ़ने और जाप की सुविधाएँ चलाने के लिए उपयोग होती है।"
            )
            privacySection(
                "3. खाता और सहेजे गए श्लोक",
                "आप बिना खाता बनाए भगवद्गीता पढ़ सकते हैं और मंत्र जाप कर सकते हैं। यदि आप साइन इन करते हैं, तो आपके खाते से जुड़े सहेजे गए श्लोक और खाता जानकारी ऑनलाइन सुरक्षित की जा सकती है। साइन आउट करने पर ऐप आपके खाते से जुड़ी सुविधाओं का उपयोग बंद कर देता है।"
            )
            privacySection(
                "4. भगवद्गीता की सामग्री",
                "अध्यायों और श्लोकों की सामग्री उपलब्ध सार्वजनिक भगवद्गीता डेटा स्रोत से प्राप्त की जाती है। सामग्री लोड करने के लिए इंटरनेट कनेक्शन की आवश्यकता हो सकती है।"
            )
            privacySection(
                "5. ऑडियो सुविधा",
                "यदि आप किसी श्लोक का ऑडियो चलाते हैं, तो उस श्लोक का पाठ ऑडियो तैयार करने वाली संबंधित सेवा को भेजा जा सकता है। ऑडियो सुविधा का उपयोग वैकल्पिक है।"
            )
            privacySection(
                "6. सुरक्षा",
                "हम उपलब्ध सुरक्षा उपायों का उपयोग करते हैं और ऐप में निजी सेवा कुंजियाँ शामिल नहीं करते। फिर भी इंटरनेट पर डेटा भेजने या किसी ऑनलाइन सेवा का उपयोग करने में पूर्ण सुरक्षा की गारंटी नहीं दी जा सकती।"
            )
            privacySection(
                "7. बच्चों की गोपनीयता",
                "यह ऐप 13 वर्ष से कम आयु के बच्चों से जानबूझकर निजी जानकारी एकत्र करने के लिए नहीं बनाया गया है।"
            )
            privacySection(
                "8. आपके विकल्प",
                "आप बिना साइन इन किए ऐप का मुख्य उपयोग कर सकते हैं। आप अपने डिवाइस की सेटिंग से ऐप का स्थानीय डेटा मिटा सकते हैं। खाते से जुड़ी जानकारी हटाने के अनुरोध के लिए हमसे संपर्क करें।"
            )
            privacySection(
                "9. नीति में बदलाव",
                "ऐप की सुविधाओं या लागू नियमों में बदलाव होने पर इस नीति को अपडेट किया जा सकता है। अपडेट की तारीख इसी पृष्ठ पर दिखाई जाएगी।"
            )
            privacySection(
                "10. संपर्क",
                "${AppConfig.COMPANY_NAME}\nईमेल: ${AppConfig.COMPANY_EMAIL}\nवेबसाइट: ${AppConfig.Social.WEBSITE}"
            )
        }
    }
}

private fun LazyListScope.privacySection(title: String, body: String) {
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
