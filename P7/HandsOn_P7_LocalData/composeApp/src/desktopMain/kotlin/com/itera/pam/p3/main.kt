package com.itera.pam.p3
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.itera.pam.p7.data.DatabaseDriverFactory
import com.itera.pam.p7.data.DatabaseProvider
fun main() = application {
    DatabaseProvider.initialize(DatabaseDriverFactory())
    Window(onCloseRequest = ::exitApplication, title = "P7 - Local Data Storage") { App() }
}
