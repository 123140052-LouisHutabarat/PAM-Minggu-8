// File: androidMain/kotlin/org/example/project/di/AppModule.kt
// PENTING: File ini ada di androidMain bukan commonMain
// karena MyApplication (Android) yang butuh akses ke module ini
package org.example.project.di

import org.example.project.ViewModel.NotesViewModel
import org.example.project.ViewModel.SettingsViewModel
import org.example.project.data.AppSettings
import org.example.project.data.NoteRepository
import org.example.project.db.BatteryInfo
import org.example.project.db.DatabaseDriverFactory
import org.example.project.db.DeviceInfo
import org.example.project.db.NetworkMonitor
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

// Satu module gabungan - lebih simpel dan tidak ada masalah visibility
val appModule = module {
    // Database driver - pakai androidContext() untuk dapat Context
    single { DatabaseDriverFactory(androidContext()) }

    // Data layer
    single { AppSettings() }
    single { NoteRepository(get()) }

    // Platform services (expect/actual)
    single { DeviceInfo() }
    single { NetworkMonitor(androidContext()) }
    single { BatteryInfo(androidContext()) }

    // ViewModels
    viewModel { NotesViewModel(get()) }
    viewModel { SettingsViewModel(get()) }
}