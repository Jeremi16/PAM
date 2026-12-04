package com.itera.pam.p3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.itera.pam.p3.data.LaporanUiState
import com.itera.pam.p3.data.SumberLaporanJaringan
import com.itera.pam.p3.nav.RuteAsisten
import com.itera.pam.p3.nav.RuteBeranda
import com.itera.pam.p3.nav.RuteDetail
import com.itera.pam.p3.nav.RuteForm
import com.itera.pam.p3.nav.RuteProfil
import com.itera.pam.p3.ui.FormLaporan
import com.itera.pam.p3.ui.LayarDetail
import com.itera.pam.p3.ui.LayarUtama
import com.itera.pam.p3.viewmodel.DetailViewModel
import com.itera.pam.p3.viewmodel.FormLaporanViewModel
import com.itera.pam.p3.viewmodel.LaporanJaringanViewModel
import com.itera.pam.p3.latihan.Handson1Counter
import com.itera.pam.p3.latihan.Handson2RegistrationForm
import com.itera.pam.p3.latihan.Handson3TodoApp
import com.itera.pam.p3.layar.DemoStateForm
import com.itera.pam.p3.latihan.HttpRestDemo

@Composable
fun App() {
    MaterialTheme {
        val nav = rememberNavController()
        val sumberJaringan = remember { SumberLaporanJaringan() }
        val laporanViewModel: LaporanJaringanViewModel = viewModel(factory = viewModelFactory {
            initializer { LaporanJaringanViewModel(sumberJaringan) }
        })
        val daftarState by laporanViewModel.state.collectAsState()
        LaunchedEffect(Unit) { laporanViewModel.muat() }
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = { MenuBawah(nav) },
        ) { padding ->
            NavHost(navController = nav, startDestination = RuteBeranda, modifier = Modifier.padding(padding)) {
                composable<RuteBeranda> {
                    when (val state = daftarState) {
                        LaporanUiState.Loading -> androidx.compose.foundation.layout.Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) { androidx.compose.material3.CircularProgressIndicator() }
                        is LaporanUiState.Success -> LayarUtama(semua = state.laporan, onLapor = { nav.navigate(RuteForm) }, onPilih = { nav.navigate(RuteDetail(it.id)) })
                        LaporanUiState.Kosong -> {
                            Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text("Belum ada laporan.")
                                Button(onClick = laporanViewModel::muat) { Text("Muat ulang") }
                            }
                        }
                        is LaporanUiState.Error -> {
                            Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(state.message)
                                Button(onClick = laporanViewModel::muat) { Text("Coba lagi") }
                            }
                        }
                    }
                }
                composable<RuteDetail> { entry ->
                    val rute = entry.toRoute<RuteDetail>()
                    val vm: DetailViewModel = viewModel(
                        key = "detail-${rute.id}",
                        factory = viewModelFactory { initializer { DetailViewModel(rute.id, sumberJaringan) } },
                    )
                    LayarDetail(vm, kembali = { nav.popBackStack() })
                }
                composable<RuteForm> {
                    val vm: FormLaporanViewModel = viewModel(factory = viewModelFactory {
                        initializer { FormLaporanViewModel(laporanViewModel) }
                    })
                    val state by vm.uiState.collectAsState()
                    FormLaporanScreen(
                        state = state,
                        onJudulChange = vm::ubahJudul,
                        onLokasiChange = vm::ubahLokasi,
                        onDeskripsiChange = vm::ubahDeskripsi,
                        onKirim = { vm.kirim(it) },
                        onKosongkan = vm::kosongkan,
                        selesai = { nav.popBackStack() },
                    )
                }
                composable<RuteAsisten> {
                    Handson3TodoApp()
                }
                composable<RuteProfil> {
                    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        HttpRestDemo()
                        Text("Bagian 1 — Demo state", style = MaterialTheme.typography.titleMedium)
                        DemoStateForm()
                        Text("Hands-on 1 — Counter", style = MaterialTheme.typography.titleMedium)
                        Handson1Counter()
                        Text("Hands-on 2 — Form registrasi", style = MaterialTheme.typography.titleMedium)
                        Handson2RegistrationForm()
                    }
                }
            }
        }
    }
}

@Composable
private fun FormLaporanScreen(
    state: com.itera.pam.p3.viewmodel.FormLaporanUiState,
    onJudulChange: (String) -> Unit,
    onLokasiChange: (String) -> Unit,
    onDeskripsiChange: (String) -> Unit,
    onKirim: ((Boolean) -> Unit) -> Unit,
    onKosongkan: () -> Unit,
    selesai: () -> Unit,
) {
    var kirimBerhasil by remember { mutableStateOf(false) }
    LaunchedEffect(kirimBerhasil) {
        if (kirimBerhasil) {
            selesai()
            kirimBerhasil = false
        }
    }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Top) {
        FormLaporan(
            judul = state.judul, lokasi = state.lokasi, deskripsi = state.deskripsi,
            bisaKirim = state.bisaKirim, pesanGalat = state.pesanGalat,
            onJudulChange = onJudulChange, onLokasiChange = onLokasiChange,
            onDeskripsiChange = onDeskripsiChange, onKirim = {
                onKirim { berhasil -> kirimBerhasil = berhasil }
            }, onKosongkan = onKosongkan,
        )
    }
}

@Composable
private fun MenuBawah(nav: NavHostController) {
    val entry by nav.currentBackStackEntryAsState()
    val destination = entry?.destination
    val tabs = listOf(
        Triple(RuteBeranda, "Beranda", Icons.Default.Home),
        Triple(RuteAsisten, "Asisten", Icons.Default.SmartToy),
        Triple(RuteProfil, "Profil", Icons.Default.Person),
    )
    NavigationBar {
        tabs.forEach { (route, label, icon) ->
            val selected = when (route) {
                RuteBeranda -> destination?.hasRoute<RuteBeranda>() == true
                RuteAsisten -> destination?.hasRoute<RuteAsisten>() == true
                else -> destination?.hasRoute<RuteProfil>() == true
            }
            NavigationBarItem(
                selected = selected,
                onClick = { nav.pindahTab(route) },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label) },
            )
        }
    }
}

private fun NavHostController.pindahTab(route: Any) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
private fun LayarPlaceholder(judul: String, isi: String) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(judul, style = MaterialTheme.typography.headlineMedium)
        Text(isi)
    }
}
