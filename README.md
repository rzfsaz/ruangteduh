<div align="center">
  <img src="dist/icon.svg" alt="Ikon Teduh" width="72" />
  <h1>Ruang Teduh</h1>
  <p><strong>Ambil jeda. Dekat kembali.</strong></p>
  <p>Waktu salat, adzan, arah kiblat, dan ruang dzikir dalam satu aplikasi Android gratis.</p>
  <p>
    <a href="https://github.com/rzfsaz/ruangteduh/releases/latest"><img alt="Rilis terbaru" src="https://img.shields.io/github/v/release/rzfsaz/ruangteduh?style=flat-square&color=174cc6"></a>
    <img alt="Android" src="https://img.shields.io/badge/Android-tersedia-174cc6?style=flat-square">
    <img alt="iOS" src="https://img.shields.io/badge/iOS-belum%20tersedia-c4d8fa?style=flat-square&labelColor=174cc6">
  </p>
</div>

<p align="center">
  <img src="assets/teduh-pratinjau.jpg" alt="Tampilan beranda Teduh di Android" width="300" />
</p>

**Ambil jeda. Dekat kembali.** Teduh membantu kamu menjaga waktu salat dan menemukan ruang kecil untuk ibadah di tengah hari yang sibuk.

## Fitur

- **Jadwal salat Indonesia** dari tabel Kemenag RI melalui data terbuka Sajadah. Pilih daerah sendiri atau gunakan lokasi saat aplikasi dibuka.
- **Offline di Bali dan Jawa.** Jadwal 2026–2027 untuk 124 wilayah di Bali dan Jawa tersimpan di aplikasi. Daerah lain dapat memuat jadwal saat internet tersedia.
- **Pengingat salat** lima menit sebelumnya dan adzan dari rekaman offline.
- **Kompas kiblat yang lebih mudah diikuti.** Emoji 🕋 menunjuk relatif ke atas ponsel saat sensor cukup akurat; sudut dari utara sejati tetap tersedia saat sensor belum siap.
- **Tiga tema**: terang, gelap, dan biru; pilihan tersimpan di perangkat.
- **Hadis hari ini** yang berganti tiap hari, tersedia offline, dan disertai tautan rujukan.
- **Dzikir dan checklist salat** tanpa akun, iklan, atau langganan.
- **Masukan langsung ke pengembang** lewat [Telegram @noutq](https://t.me/noutq).

## Coba versi Android

**[Unduh APK Teduh 1.0.8](https://github.com/rzfsaz/ruangteduh/releases/download/v1.0.8/Teduh-1.0.8.apk)** · [Lihat catatan rilis](https://github.com/rzfsaz/ruangteduh/releases/latest)

Di halaman release tersedia APK untuk dipasang langsung dan file checksum. Distribusi saat ini lewat GitHub; publikasi toko aplikasi sedang tidak direncanakan.

Agar pengingat berjalan tepat waktu, izinkan notifikasi dan alarm tepat waktu, aktifkan tanggal serta waktu otomatis, lalu gunakan tombol uji alarm di Pengaturan. Penghemat baterai dan mode Jangan Ganggu mengikuti aturan HP masing-masing.

## iOS

Versi iOS belum tersedia. Build yang ada saat ini khusus Android.

## Waktu salat dan lokasi

Teduh memakai tabel jadwal apa adanya dan menyimpan data agar tetap terlihat saat offline. Jika jadwal untuk tanggal atau wilayah belum tersedia, aplikasi tidak menggantinya diam-diam dengan hitungan perkiraan. GPS diperbarui saat aplikasi digunakan atau dibuka kembali. Teduh tidak melacak lokasi terus-menerus di latar belakang.

Pastikan daerah yang tampil sesuai lokasimu. Untuk arah kiblat yang spesifik, gunakan GPS dan letakkan ponsel datar saat kompas aktif.

## Menjalankan source

Perlu Node.js, JDK 21, dan Android SDK 36.

```sh
npm ci
npm run android:sync
npm test
```

Buat `android/local.properties` yang menunjuk ke Android SDK, lalu jalankan:

```sh
cd android
./gradlew :app:testDebugUnitTest :app:assembleDebug
```

APK release di GitHub memakai kunci penandatangan pemilik proyek. Kunci tersebut tidak disimpan dalam repository; build lokal perlu kunci rilis milik pembuat build sendiri.

## Privasi dan sumber

Teduh tidak memerlukan akun atau analitik. Preferensi, checklist salat, hitungan dzikir, serta cache jadwal disimpan di perangkat. GPS tidak dikirim ke server Teduh; permintaan jadwal menggunakan ID wilayah dan tahun. Android Geocoder dapat memproses koordinat untuk menemukan nama daerah mengikuti layanan perangkat.

- [Sumber dan lisensi komponen](dist/NOTICE.txt)
- [Pemeriksaan versi 1.0.8](docs/QA-1.0.8.md)
- [Catatan rilis 1.0.8](releases/1.0.8.md)

## Proyek

APK terbaru tersedia gratis di GitHub Releases. Source tersedia untuk dipelajari; izin penggunaan ulang source belum ditetapkan. Lisensi komponen pihak ketiga tercantum di `dist/NOTICE.txt` dan `dist/licenses/`.
