<div align="center">
  <img src="dist/icon.svg" alt="Ikon Teduh" width="72" />
  <h1>Teduh</h1>
  <p><strong>Ambil jeda. Dekat kembali.</strong></p>
  <p>Teman ibadah harian yang tenang, segar, dan gratis untuk Android.</p>
  <p>
    <a href="https://github.com/rzfsaz/teduh-android/releases/latest"><img alt="Rilis terbaru" src="https://img.shields.io/github/v/release/rzfsaz/teduh-android?style=flat-square&color=52785f"></a>
    <img alt="Android 7+" src="https://img.shields.io/badge/Android-7%2B-52785f?style=flat-square">
    <img alt="Bahasa Indonesia" src="https://img.shields.io/badge/bahasa-Indonesia-ddeea5?style=flat-square&labelColor=33473a">
  </p>
</div>

<p align="center">
  <img src="assets/teduh-pratinjau.jpg" alt="Tampilan beranda Teduh di Android" width="300" />
</p>

Teduh membantu kamu menjaga ritme ibadah di tengah hari yang ramai: lihat jadwal salat untuk daerahmu, dengar adzan, temukan arah kiblat, dan lanjutkan dzikir tanpa perlu membuat akun.

## Yang ada di dalamnya

- **Jadwal salat Indonesia** berdasarkan tabel Kemenag RI melalui data terbuka Sajadah. Pilih daerah manual atau izinkan lokasi saat aplikasi dipakai.
- **Tetap berguna saat offline.** Jadwal 2026–2027 untuk 124 wilayah di Bali dan Jawa serta Makassar disimpan di aplikasi. Daerah lain dapat mengambil jadwal saat internet tersedia.
- **Pengingat sebelum dan saat salat.** Alarm Android dijadwalkan untuk pengingat lima menit lebih awal dan adzan. Rekaman adzan tersedia offline.
- **Kiblat dari sensor HP**, dengan koreksi utara sejati dan petunjuk kalibrasi.
- **Ruang dzikir dan penanda salat** dengan progres yang disimpan di perangkat.
- **Gratis dan tanpa iklan.** Dukungan sukarela satu kali lewat Google Play sedang disiapkan; donasi tidak membuka fitur khusus.

## Unduh Teduh 1.0.3

**[Buka halaman GitHub Release](https://github.com/rzfsaz/teduh-android/releases/latest)** untuk mengunduh file:

- `Teduh-1.0.3.apk` — aplikasi yang bisa dipasang langsung di Android 7 atau lebih baru.
- `Teduh-1.0.3.aab` — paket untuk proses unggah dan pengujian di Google Play Console; file ini tidak dipasang langsung seperti APK.
- File `.sha256` — checksum untuk memeriksa unduhan.

Ini adalah **preview publik untuk pengujian**, belum rilis Google Play. Android mungkin meminta izin memasang aplikasi dari browser atau pengelola file. Sebelum mengandalkan alarm, izinkan notifikasi dan alarm tepat waktu, gunakan waktu otomatis, lalu uji di HP kamu. Penghemat baterai, mode jangan ganggu, dan pengaturan tiap merek HP dapat memengaruhi alarm.

## Jadwal dan ketepatan

Jadwal resmi yang tersedia dipakai apa adanya; aplikasi tidak mengubah angka tabel. Cache diperbarui saat aplikasi dibuka atau diminta, lalu disimpan agar layar tetap stabil ketika offline. Bila jadwal untuk tanggal atau daerah belum tersedia, Teduh tidak menggantinya diam-diam dengan hitungan perkiraan dan tidak menjadwalkan alarm untuk data yang hilang.

> Jadwal salat adalah hal penting. Cocokkan daerah dan waktunya dengan sumber setempat, terutama sebelum mengandalkan alarm. Uji suara dan ketepatan alarm pada perangkat Android yang akan dipakai.

GPS diperbarui saat aplikasi digunakan atau dibuka kembali. Teduh tidak melacak lokasi terus-menerus di latar belakang. Saat aplikasi ditutup, alarm memakai lokasi terakhir yang tersimpan.

## Mulai dari source

**Perlu:** Node.js, JDK 21, dan Android SDK 36.

```sh
npm ci
npm test
npm run android:sync
```

Buat `android/local.properties` dengan `sdk.dir` yang menunjuk ke Android SDK di komputermu, lalu:

```sh
cd android
./gradlew :app:testDebugUnitTest :app:assembleDebug
```

APK debug akan dibuat di `android/app/build/outputs/apk/debug/app-debug.apk`. Kunci rilis tidak disimpan dalam repository. Untuk publikasi Play, siapkan konfigurasi upload key milikmu dan buat produk donasi di Play Console dengan ID `teduh_tip_5000`, `teduh_tip_10000`, `teduh_tip_25000`, dan `teduh_tip_50000`.

## Privasi dan sumber

Teduh tidak memerlukan akun atau analitik. Preferensi, checklist salat, hitungan dzikir, dan cache disimpan di perangkat. Lokasi GPS tidak dikirim ke server Teduh; permintaan jadwal memakai ID daerah dan tahun. Android Geocoder dapat memproses koordinat untuk mencari nama daerah, mengikuti layanan pada perangkat.

- [Draf kebijakan privasi](legal/privacy-policy-draft.md) — masih perlu email pengelola dan peninjauan sebelum dipakai sebagai kebijakan publik.
- [Sumber dan lisensi komponen](dist/NOTICE.txt)
- [Catatan QA 1.0.3](docs/QA-1.0.3.md)
- [Catatan rilis](releases/1.0.3.md)

## Kondisi pengujian

Tes JavaScript dan unit test Android telah dijalankan pada build ini. Data jadwal juga diperiksa silang terhadap sumber pembanding untuk 19.220 waktu di Bali, Jawa, dan Makassar pada Oktober 2026; pemeriksaan silang bukan sertifikasi Kemenag. Build ini **belum diuji pada HP Android fisik atau melalui transaksi Google Play**. Alarm di latar belakang, sensor kiblat, dan pembelian perlu diuji lagi pada perangkat dan akun Play Console sebelum rilis toko.

## Lisensi

Belum ada file lisensi untuk source repository ini. Komponen pihak ketiga dan aset masing-masing mengikuti lisensi yang dicantumkan di `dist/NOTICE.txt` dan folder `dist/licenses/`.
