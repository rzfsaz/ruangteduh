# Laporan QA Ruang Teduh 1.0.4

**Tanggal pemeriksaan:** 6 Desember 2026  
**Paket:** `id.teduh.ibadah`, versionCode 5, versionName 1.0.4  
**Status:** preview Android untuk satu putaran uji pemilik sebelum menyiapkan Google Play.

## Pemeriksaan build

- `npm test`: 16 dari 16 tes JavaScript lulus, termasuk zona waktu, pergantian tanggal, pencocokan wilayah, jadwal Bali/Jawa 2026–2027, konversi UTC, dan arah kiblat.
- `:app:assembleRelease`, `:app:bundleRelease`, dan `:app:lintRelease`: berhasil.
- Android lint melaporkan 0 error dan 33 peringatan. Peringatan yang tercatat mencakup resource template tak terpakai, dependensi, dan konfigurasi Android yang dapat diperbarui.
- APK rilis diverifikasi dengan `apksigner`. Sertifikatnya tetap sama dengan versi 1.0.3, sehingga paket dapat dipasang sebagai pembaruan pada instalasi bertanda tangan yang sama.
- AAB diverifikasi dengan `jarsigner`; tanda tangan memakai sertifikat upload Teduh.
- Berkas di GitHub Release memiliki checksum SHA-256 yang disertakan sebagai file `.sha256`.

## Pemeriksaan UI dan aksesibilitas

- Preview Kiblat diperiksa pada lebar ponsel 375 piksel CSS. Lebar dokumen dan kontennya sama, tanpa gulir horizontal.
- Untuk Kota Denpasar, sudut kiblat terhitung 293,754°. Posisi emoji 🕋 pada kompas berada di sudut yang sama; penanda tetap terbaca jelas di ujung jarum.
- Browser preview tidak menyediakan sensor magnetometer. UI menampilkan status sensor tidak tersedia dan tetap memperlihatkan sudut dari utara sejati.
- Sakelar tema gelap diuji aktif, halaman dimuat ulang, lalu status sakelar dan tema gelap tetap aktif. Preview dikembalikan ke tema terang setelah pemeriksaan.
- Kontras teks sekunder tema terang: `#5b695c` pada `#f7f8f2` = 5,43:1. Tema gelap: teks utama `#e9efe7` pada `#111813` = 15,44:1, teks sekunder `#a8b4a9` pada `#111813` = 8,39:1, dan teks tombol `#f3f7ed` pada `#557451` = 4,83:1.
- Ring fokus tema terang `#254e3b` pada `#f7f8f2` = 8,81:1; tema gelap `#d1ea92` pada `#111813` = 13,66:1. Batas kontrol yang diperkuat mencapai minimal 3,28:1 pada permukaan terang dan 3,43:1 pada permukaan gelap yang diperiksa.
- `Mode gelap` tetap berupa tombol native dengan role switch, nama aksesibel, dan status checked yang diperbarui.

## Yang belum dibuktikan pada perangkat

Pemilik melaporkan Teduh 1.0.3 berjalan baik di HP Android miliknya. Build 1.0.4 ini belum diuji di HP fisik. Preview browser tidak membuktikan perilaku sensor atau alarm Android. Pada ponsel, uji kembali:

- arah kompas saat ponsel diputar dan setelah berpindah lokasi;
- mode gelap setelah aplikasi ditutup dan dibuka kembali;
- notifikasi pengingat lima menit dan adzan tepat waktu, termasuk saat aplikasi di latar belakang;
- jadwal offline, izin notifikasi/alarm, serta pengaruh hemat baterai dan Jangan Ganggu.

Kondisi sensor tanpa magnetometer sudah diperiksa di preview; sensor nyata, alarm terkunci layar, perubahan zona/jam, mulai ulang perangkat, dan perilaku khusus tiap merek Android belum diuji di build ini. Google Play Billing belum diuji dengan produk Play Console. Produk donasi produksi belum dibuat. iOS belum dibuat; label “coming soon” hanya menyatakan rencana.

## Antislop Delivery Gate — perubahan 1.0.4

**Design Read:** aplikasi ibadah harian berbahasa Indonesia dengan suasana hijau Teduh. Arah visual tetap tenang dan terukur untuk membantu orientasi Kiblat serta penggunaan malam hari. Dials: **ENERGY 2 / RHYTHM 2 / MOTION 1**.

- **R-03 PASS:** kompas dan layar Pengaturan diperiksa pada lebar ponsel; tidak ada overflow horizontal.
- **R-25 PASS:** pasangan warna yang dicantumkan di atas diukur dengan checker kontras dari skill `antislop-human`; teks normal memenuhi 4,5:1 dan batas kontrol yang diperiksa memenuhi 3:1.
- **R-27 PASS:** status sensor tidak tersedia menyampaikan alasan dan tetap menampilkan sudut kiblat dari utara sejati.
- **R-34 PASS:** tema gelap tersedia melalui sakelar yang tersimpan dan bertahan setelah reload.
- **R-35 PASS:** preview responsif diperiksa untuk layar Kiblat dan Pengaturan. Ini bukan pengganti uji pada ponsel Android fisik.
- **R-39 PASS:** sakelar memakai elemen tombol dengan role switch, nama yang jelas, dan status checked; fokus keyboard mendapat ring kontras tinggi.
- **R-40 PASS:** perubahan ini tidak menambahkan media atau skrip pihak ketiga.

Gate dasar dan batas fitur 1.0.3 tercatat di [laporan QA 1.0.3](QA-1.0.3.md). Tidak ada klaim bahwa build 1.0.4 telah lulus uji perangkat, sensor magnetometer, alarm terkunci layar, atau transaksi Play.

## Artefak

- `Teduh-1.0.4.apk`: pemasangan langsung di Android.
- `Teduh-1.0.4.aab`: paket untuk Play Console; bukan untuk pemasangan langsung.
- File `.sha256`: checksum masing-masing paket.
- [Catatan rilis 1.0.4](../releases/1.0.4.md).
