package com.itera.pam.p7
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.itera.pam.p7.data.DatabaseDriverFactory
import com.itera.pam.p7.data.DatabaseProvider
import com.itera.pam.p7.ui.App
class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); DatabaseProvider.initialize(DatabaseDriverFactory(applicationContext)); setContent { App() } }
}
