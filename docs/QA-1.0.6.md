# Ruang Teduh 1.0.6: tema biru dan perataan kontrol

## Arah visual

Perubahan ini mengikuti permintaan pemilik agar tema biru terasa lebih biru. Latar biru langit dan tombol kobalt membuat warna terlihat jelas di layar HP; teks navy menjaga keterbacaan. Lengkung ilustrasi beranda memakai biru agar serasi dengan kompas, kartu hadis, dan panel dzikir.

Design Read: aplikasi ibadah harian Indonesia dengan warna biru langit dan laut; ENERGY 2 / RHYTHM 2 / MOTION 1. Perubahan mencakup palet tema, perataan kontrol, dan nomor versi.

## Perataan ikon dan teks

Tombol tutup dialog sebelumnya berukuran 32 × 32 piksel dengan padding bawaan `1px 6px`; pengukuran browser menemukan pusat SVG bergeser 3 piksel ke kanan. Tombol kini berukuran 44 × 44 piksel dengan padding nol dan ikon 20 × 20 piksel di tengah. SVG di dalam kontrol tidak lagi mengikuti baseline teks. Label navigasi, tombol, pilihan dzikir, dan zona waktu dirapikan dengan tinggi baris serta perataan yang eksplisit.

## Hasil pemeriksaan UI

- Pusat ikon × sesudah perbaikan: selisih 0 piksel pada sumbu X dan Y terhadap pusat tombol.
- Pusat ikon keempat tombol navigasi: selisih horizontal 0 piksel terhadap pusat tombol pada lebar 375 piksel.
- Beranda, Jadwal, Kiblat, dan Dzikir memiliki lebar dokumen yang sama dengan viewport pada 320 serta 375 piksel. Beranda juga diperiksa pada 1280 piksel tanpa overflow horizontal.
- Dialog lokasi dibuka dan ditutup melalui tombol × serta Escape. Dialog konfirmasi reset dzikir dibuka lalu dibatalkan tanpa menghapus hitungan.
- Ketiga radio tema dipilih melalui UI pada layar 320 piksel. Tema biru tetap terpilih setelah reload, dengan warna browser `#e3edff`.
- Tidak ada galat aplikasi yang tercatat pada log console browser selama pemeriksaan.

## Kontras warna

Diukur dengan checker `antislop-human`:

| Pasangan | Rasio | Hasil |
| --- | --- | --- |
| Teks navy `#102d60` pada kartu `#9fc5ff` | 7,60:1 | PASS teks |
| Teks sekunder `#2f4d76` pada kartu `#9fc5ff` | 4,87:1 | PASS teks |
| Teks sekunder pada latar `#e3edff` | 7,29:1 | PASS teks |
| Tab aktif `#174cc6` pada `#c4d8fa` | 5,04:1 | PASS teks |
| Teks terang `#f5faff` pada kobalt `#174cc6` | 6,93:1 | PASS teks |
| Batas kontrol `#355e9e` pada `#9fc5ff` | 3,67:1 | PASS batas kontrol |

## Delivery Gate untuk perubahan ini

- Hard Gate PASS (R-03, R-25, R-26, R-32, R-34, R-35, R-39): pengukuran dan interaksi di atas memastikan kontrol yang dirapikan berfungsi, tombol tutup terpusat, tema dapat dipilih, dan teks memenuhi kontras yang diuji. Kontrol mempertahankan elemen native dan nama aksesibel.
- Purpose-Gate PASS (R-01, R-22, R-31): warna kobalt menjadikan tema biru lebih jelas sesuai permintaan pemilik; ilustrasi lengkung ibadah mengikuti palet yang sama. Padding nol menghilangkan pergeseran ikon yang terukur.
- Liveliness PASS: ENERGY 2 / RHYTHM 2 / MOTION 1; kartu waktu dan kompas menjadi fokus tiap layar, dengan motif lengkung Teduh pada beranda.
- Craftsmanship PASS untuk lingkup perubahan: verifikasi ukuran layar, perataan ikon, pilihan tema, dan kontras dicatat di atas. Tidak ada klaim hasil uji perangkat fisik.

## Build Android

- `npm run android:sync` dan `:app:assembleRelease` berhasil.
- `:app:lintRelease`: 0 error, 33 peringatan resource, ikon, dan konfigurasi proyek.
- APK diverifikasi dengan `apksigner` untuk skema v2 dan v3; sertifikat sama dengan rilis 1.0.5.
- CSS, HTML, dan JavaScript yang dibundel dalam APK cocok byte demi byte dengan aset yang diperiksa.
- Paket `id.teduh.ibadah`, versionName 1.0.6, versionCode 7. APK dan checksum SHA-256 tersedia dalam GitHub Release.
- Pemeriksaan ini dilakukan pada pratinjau browser dan hasil build. Pengujian ulang sensor serta alarm di HP fisik belum dilakukan untuk versi ini.
