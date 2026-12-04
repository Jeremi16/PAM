package com.itera.pam.p10.solusi

actual fun kunciGemini(): String = System.getenv("GEMINI_API_KEY") ?: ""
