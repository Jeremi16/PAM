package com.itera.pam.p9

actual fun getPlatformName(): String = "Desktop JVM ${System.getProperty("java.version")}"

actual fun vibrate() {
    println("Desktop tidak mendukung getar (vibrate) — no-op.")
}

actual fun hasCameraPermission(): Boolean = true // stub: model permission Desktop di luar cakupan hands-on ini
actual fun requestCameraPermission(onResult: (Boolean) -> Unit) = onResult(true)
actual fun openAppSettings() { println("Pengaturan aplikasi tidak tersedia di desktop.") }
actual fun takeEvidencePhoto(onResult: (Boolean) -> Unit) = onResult(false)
