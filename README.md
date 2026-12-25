# QuestFirebase_0185 - Aplikasi Pengelolaan Data Siswa

Repositori ini dikembangkan untuk memenuhi tugas Praktikum Pengembangan Aplikasi Mobile (Firebase / Cloud Firestore & Jetpack Compose).

## Anggota / Identitas
- **Nama Proyek:** QuestFirebase_0185
- **Platform:** Android (Jetpack Compose, Material 3, MVVM Architecture, Navigation, Firebase Firestore)

---

## Fitur & Screenshot Operasi Aplikasi

<img width="395" height="859" alt="Screenshot 2026-12-25 175010" src="https://github.com/user-attachments/assets/84195ed5-9263-4bfa-b9a3-4827a2ad6291" />
<img width="388" height="854" alt="Screenshot 2026-12-25 174938" src="https://github.com/user-attachments/assets/ff7d31eb-b237-4825-8669-822eef7c5b3f" />
<img width="395" height="851" alt="Screenshot 2026-12-25 174921" src="https://github.com/user-attachments/assets/77142578-62d2-45b2-a0f0-a39c51d4c82f" />
<img width="398" height="857" alt="Screenshot 2026-12-25 174906" src="https://github.com/user-attachments/assets/71bb6b11-9d28-4614-9765-309cb6734f6a" />


---

## Riwayat Commit Git (31 Commit)
Repositori ini memiliki lebih dari 20 commit dengan pesan berbahasa Indonesia:
1. `Inisialisasi proyek awal praktikum 10`
2. `Menambahkan dependensi Retrofit dan kotlinx.serialization di gradle`
3. `Mengonfigurasi plugin Kotlin serialization dan compose di build.gradle`
4. `Membuat file model data DataSiswa.kt`
5. `Menambahkan anotasi @Serializable dan @SerialName pada model DataSiswa`
6. `Membuat antarmuka ServiceApiSiswa untuk endpoint Retrofit`
7. `Menambahkan fungsi getSiswa pada ServiceApiSiswa`
8. `Menambahkan fungsi postSiswa pada ServiceApiSiswa`
9. `Membuat antarmuka RepositoryDataSiswa.kt`
10. `Membuat implementasi JaringanRepositoryDataSiswa.kt`
11. `Membuat antarmuka ContainerApp untuk dependency injection manual`
12. `Membuat implementasi DefaultContainerApp`
13. `Membuat kelas AplikasiDataSiswa untuk Application context`
14. `Mengatur nama aplikasi dan tema pada AndroidManifest.xml`
15. `Membuat antarmuka DestinasiNavigasi.kt`
16. `Membuat objek DestinasiHome untuk rute halaman utama`
17. `Membuat objek DestinasiEntry untuk rute halaman tambah siswa`
18. `Membuat komponen NavHost pada PetaNavigasi.kt`
19. `Membuat komponen SiswaTopAppBar yang dapat bernavigasi kembali`
20. `Membuat HomeViewModel untuk manajemen state halaman home`
21. `Menambahkan fungsi loadSiswa pada HomeViewModel`
22. `Membuat sealed interface StatusUiSiswa untuk penanganan status UI`
23. `Membuat EntryViewModel untuk manajemen state form tambah data`
24. `Menambahkan fungsi validasiInput dan addSiswa pada EntryViewModel`
25. `Membuat PenyediaViewModel untuk factory ViewModel`
26. `Membuat HalamanHome dengan Scaffold dan FloatingActionButton`
27. `Membuat komponen DaftarSiswa dan ItemSiswa dengan aksi klik`
28. `Membuat HalamanEntry dengan FormTambahSiswa dan tombol submit`
29. `Memperbaiki error resource loading_img.xml, tema, dan verifikasi build sukses`
30. `Mengonfigurasi Firebase Firestore dan google-services.json untuk proyek Xuzi`
31. `Menghapus google-services.json dari pelacakan git dan memperbarui .gitignore`
