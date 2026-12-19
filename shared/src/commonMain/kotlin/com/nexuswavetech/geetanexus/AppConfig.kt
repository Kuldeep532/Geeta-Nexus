package com.nexuswavetech.geetanexus

object AppConfig {
    const val APP_NAME = "Geeta Nexus"
    const val DEVELOPER_NAME = "Kuldeep Kumar Yadav"
    const val COMPANY_NAME = "Geeta Nexus"
    var GOOGLE_WEB_CLIENT_ID: String = ""
    const val COMPANY_EMAIL = "kuldeepky538@gmail.com"
    const val APP_VERSION = "2.0.0"

    const val GATEWAY_BASE_URL = "https://api-gateway.kuldeepky538.workers.dev/"
    var ED25519_PRIVATE_KEY_BASE64: String = ""

    object ApiKeyName {
        const val GEMINI = "GEMINI_AI_API_KEY"
        const val HF_CHAT = "HF_CHAT_API_KEY"
        const val HF_TTS = "HF_TTS_API_KEY"
        const val HF_STT = "HF_STT_API_KEY"
    }

    object Social {
        const val WEBSITE = "https://nexusweb.co.in"
        const val INSTAGRAM = "https://www.instagram.com/_kuldeep_kumar_yadav?hvrq=bG83bDFlazllYXZn"
        const val FACEBOOK = "https://www.facebook.com/share/1GBhTFRDT1/"
        const val WHATSAPP_CHANNEL = "https://whatsapp.com/channel/0029VbDI2cL42Dcc9m6nfm3T"
        const val LINKEDIN = "https://www.linkedin.com/in/kuldeep-kumar-yadav-36042421b?utm_source=share_via&utm_content=profile&utm_medium=member_android"
        const val X = "https://x.com/kuldeep8577"
        const val EMAIL = "mailto:kuldeepky538@gmail.com"
    }

    object HuggingFace {
        const val TTS_MODEL = "microsoft/speecht5_tts"
        const val STT_MODEL = "openai/whisper-base"
        const val CHAT_MODEL = "mistralai/Mistral-7B-Instruct-v0.2"
        const val BASE_URL = "https://api-inference.huggingface.co/models/"
    }

    object Gemini {
        const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/"
        const val MODEL = "gemini-2.0-flash"
    }

    object DharmicData {
        const val BASE_URL = "https://raw.githubusercontent.com/gita/gita/master/data/json/"
        const val CHAPTERS = "${BASE_URL}chapters.json"
        fun chapter(n: Int) = "${BASE_URL}chapter_${n}.json"
    }

    const val TOTAL_CHAPTERS = 18
    const val TOTAL_VERSES = 700

    object Notification {
        const val CHANNEL_ID = "daily_verse"
        const val CHANNEL_NAME = "Daily Verse"
        const val CHANNEL_DESC = "Daily Bhagavad Gita verse notification"
        const val WORK_TAG = "daily_verse_work"
        const val DEFAULT_HOUR = 7
        const val DEFAULT_MINUTE = 0
    }

    const val OFFLINE_CACHE_PREFS = "gita_offline_cache"
}
