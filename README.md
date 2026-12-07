<div align="center">
  <img src="dist/icon.svg" alt="Ikon Teduh" width="72" />
  <h1>Ruang Teduh</h1>
  <p><strong>Teduh, teman untuk kembali.</strong></p>
  <p>Jadwal salat, adzan, kiblat, dan dzikir dalam satu aplikasi Android yang gratis.</p>
  <p>
    <a href="https://github.com/rzfsaz/ruangteduh/releases/latest"><img alt="Rilis terbaru" src="https://img.shields.io/github/v/release/rzfsaz/ruangteduh?style=flat-square&color=52785f"></a>
    <img alt="Android" src="https://img.shields.io/badge/Android-tersedia-52785f?style=flat-square">
    <img alt="iOS" src="https://img.shields.io/badge/iOS-belum%20tersedia-ddeea5?style=flat-square&labelColor=33473a">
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

**[Unduh Teduh 1.0.7 dari GitHub Releases](https://github.com/rzfsaz/ruangteduh/releases/latest)**

Di halaman release tersedia APK untuk dipasang langsung dan file checksum. Distribusi saat ini lewat GitHub; publikasi toko aplikasi sedang tidak direncanakan.

Sebelum mengandalkan alarm, izinkan notifikasi dan alarm tepat waktu, pakai tanggal serta waktu otomatis, lalu uji di ponselmu. Penghemat baterai, mode Jangan Ganggu, force stop, dan pengaturan tiap merek ponsel dapat memengaruhi alarm.

## iOS

Versi iOS belum tersedia. Build yang ada saat ini khusus Android.

## Waktu salat dan lokasi

Teduh memakai tabel jadwal apa adanya dan menyimpan data agar tetap terlihat saat offline. Jika jadwal untuk tanggal atau wilayah belum tersedia, aplikasi tidak menggantinya diam-diam dengan hitungan perkiraan. GPS diperbarui saat aplikasi digunakan atau dibuka kembali. Teduh tidak melacak lokasi terus-menerus di latar belakang.

> Waktu salat penting. Cocokkan daerah dan jadwal yang tampil dengan sumber setempat, lalu uji alarm pada ponsel yang akan dipakai.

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

- [Draf kebijakan privasi](legal/privacy-policy-draft.md), masih perlu email pengelola dan peninjauan sebelum dipakai sebagai kebijakan publik.
- [Sumber dan lisensi komponen](dist/NOTICE.txt)
- [Catatan QA 1.0.7](docs/QA-1.0.7.md)
- [Catatan rilis 1.0.7](releases/1.0.7.md)

## Status

Pemilik sudah mencoba versi sebelumnya di ponsel Android dan melaporkan fungsi umum berjalan baik, tetapi arah kiblat pada APK masih melenceng. Versi 1.0.7 memperbaiki penunjuk kiblat dan menunggu uji ulang sensor pada ponsel pemilik. Distribusi melalui toko aplikasi sedang ditunda.

Source repository ini belum memiliki file lisensi penggunaan ulang. Komponen pihak ketiga mengikuti lisensi yang dicantumkan di `dist/NOTICE.txt` dan `dist/licenses/`.
