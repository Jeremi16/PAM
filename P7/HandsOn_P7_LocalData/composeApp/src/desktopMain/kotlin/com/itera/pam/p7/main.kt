package com.itera.pam.p7
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.itera.pam.p7.data.DatabaseDriverFactory
import com.itera.pam.p7.data.DatabaseProvider
import com.itera.pam.p7.ui.App
fun main() = application { DatabaseProvider.initialize(DatabaseDriverFactory()); Window(onCloseRequest = ::exitApplication, title = "P7 - Local Data Storage") { App() } }
