package com.itera.pam.p10

// API key dibaca per platform dan tidak pernah disimpan di source code.
expect fun kunciGemini(): String

const val GEMINI_MODEL = "gemini-2.0-flash"
const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"
