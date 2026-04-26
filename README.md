# Notes App - Minggu 8 PAM
## Platform-Specific Features: expect/actual dan Dependency Injection

**Nama** : Louis Hutabarat

**NIM** : 123140052 
 
Upgrade dari Notes App Minggu 7 dengan menambahkan **Koin Dependency Injection**, **DeviceInfo**, **NetworkMonitor**, dan **BatteryInfo** menggunakan pattern expect/actual dari Kotlin Multiplatform.

##  Link Tambahan
* **Link Google Drive (APK/Dokumentasi)**: [Klik di sini untuk mengakses](https://drive.google.com/drive/folders/1XicvDBMbmz8gUbtuc83Ny6hAGRkkTRi6?usp=sharing)

---
 
## Screenshots
 
| Device Info | Network Indicator |
|---|---|
| ![News List](https://github.com/user-attachments/assets/a9368bc2-db9c-48e6-acee-a346143d6afb) | ![Network Off](https://github.com/user-attachments/assets/8a21f43c-55d6-409e-a106-21e4bc9c613c) |
 
---
 
## Fitur Baru Minggu 8
 
### Koin Dependency Injection
- Seluruh dependencies di-inject melalui Koin
- commonModule berisi semua definisi dependency
- androidModule berisi implementasi platform Android
- Tidak ada lagi pembuatan objek manual di App.kt
### DeviceInfo (expect/actual)
- Menampilkan nama perangkat, versi OS, dan versi aplikasi
- Ditampilkan di halaman **Settings**
- Android: menggunakan Build.MODEL, Build.VERSION
### NetworkMonitor (expect/actual)
- Memantau status koneksi internet secara real-time
- Menampilkan **banner merah** saat offline
- Android: menggunakan ConnectivityManager
### BatteryInfo (expect/actual) — Bonus
- Menampilkan level baterai dan status charging
- Ditampilkan di halaman **Settings**
- Android: menggunakan BatteryManager
---

 ## Arsitektur

```
commonMain/
├── data/
│   ├── AppSettings.kt
│   └── NoteRepository.kt
├── db/
│   ├── DatabaseDriverFactory.kt  # expect class
│   ├── DeviceInfo.kt             # expect class (NEW)
│   ├── NetworkMonitor.kt         # expect class (NEW)
│   └── BatteryInfo.kt            # expect class (NEW)
├── di/
│   └── AppModule.android.kt      # Koin modules (NEW)
├── ViewModel/
│   ├── NotesViewModel.kt
│   ├── SettingsViewModel.kt      # extend ViewModel (updated)
│   ├── ProfileViewModel.kt
│   └── NewsViewModel.kt
└── UI/
    ├── App.kt                    # Koin inject (updated)
    ├── NotesScreens.kt           # + DeviceInfo UI (updated)
    └── NewsScreens.kt
 
androidMain/
└── db/
    ├── DatabaseDriverFactory.android.kt
    ├── DeviceInfo.android.kt     # actual (NEW)
    ├── NetworkMonitor.android.kt # actual (NEW)
    └── BatteryInfo.android.kt    # actual (NEW)
 
iosMain/
└── db/
    ├── DeviceInfo.ios.kt         # actual stub (NEW)
    ├── NetworkMonitor.ios.kt     # actual stub (NEW)
    └── BatteryInfo.ios.kt        # actual stub (NEW)
```
---
