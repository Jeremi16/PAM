package com.itera.pam.p9

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.ActivityResultLauncher
import androidx.core.content.ContextCompat

// Simplifikasi untuk hands-on ini: object ini di-set sekali dari
// MainActivity.onCreate sebelum UI dijalankan, supaya fungsi `actual` di
// file ini bisa mengakses Context Android tanpa perlu expect class dengan
// constructor injection. Pada aplikasi produksi, pertimbangkan DI (mis.
// Koin androidContext()) atau expect class alih-alih object global ini.
object AndroidAppContext {
    var context: Context? = null
}

object CameraActivityResult {
    var activity: ComponentActivity? = null
    private var callback: ((Boolean) -> Unit)? = null
    private lateinit var launcher: ActivityResultLauncher<String>
    fun register(owner: ComponentActivity) {
        activity = owner
        launcher = owner.registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            callback?.invoke(granted)
        }
    }
    fun requestPermission(onResult: (Boolean) -> Unit) {
        callback = onResult
        if (::launcher.isInitialized) launcher.launch(Manifest.permission.CAMERA) else onResult(false)
    }
    fun openSettings() {
        val ctx = activity ?: return
        ctx.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", ctx.packageName, null)))
    }
}

object CapturePhoto {
    private lateinit var launcher: ActivityResultLauncher<Void?>
    private var callback: ((Boolean) -> Unit)? = null
    fun register(owner: ComponentActivity) {
        launcher = owner.registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
            callback?.invoke(bitmap != null)
        }
    }
    fun launch(onResult: (Boolean) -> Unit) {
        callback = onResult
        if (::launcher.isInitialized) launcher.launch(null) else onResult(false)
    }
}

actual fun getPlatformName(): String = "Android ${Build.VERSION.SDK_INT}"

actual fun vibrate() {
    val ctx = AndroidAppContext.context ?: return
    val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val manager = ctx.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
        manager.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        ctx.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }
    vibrator.vibrate(VibrationEffect.createOneShot(200, VibrationEffect.DEFAULT_AMPLITUDE))
}

actual fun hasCameraPermission(): Boolean {
    val ctx = AndroidAppContext.context ?: return false
    return ContextCompat.checkSelfPermission(ctx, Manifest.permission.CAMERA) ==
        PackageManager.PERMISSION_GRANTED
}

actual fun requestCameraPermission(onResult: (Boolean) -> Unit) = CameraActivityResult.requestPermission(onResult)
actual fun openAppSettings() = CameraActivityResult.openSettings()
actual fun takeEvidencePhoto(onResult: (Boolean) -> Unit) = CapturePhoto.launch(onResult)
