# Laporan QA Ruang Teduh 1.0.5

**Tanggal pemeriksaan:** 6 Desember 2026

**Paket:** `id.teduh.ibadah`, versionCode 6, versionName 1.0.5

**Status:** APK Android untuk satu putaran uji pemilik. Distribusi Play Store dan App Store ditunda.

## Pemeriksaan build

- `npm test`: 20 dari 20 tes lulus. Cakupan termasuk zona waktu, perubahan tanggal, 124 wilayah Bali dan Jawa, validasi data jadwal, perhitungan arah kiblat lintang-bujur berbeda, dan rotasi hadis harian.
- `:app:testDebugUnitTest`: 19 dari 19 tes Android lulus.
- `:app:lintRelease`: 0 error dan 33 peringatan. Peringatan terutama resource yang tidak dipakai, ikon adaptif, serta versi/config Android bawaan proyek.
- `:app:assembleRelease`: berhasil. APK berukuran 7,373,627 byte.
- Tanda tangan APK diverifikasi dengan `apksigner` (skema v2 dan v3). SHA-256 sertifikat sama dengan APK 1.0.4, jadi pembaruan dapat dipasang di atas versi yang memakai kunci yang sama.
- APK yang diunggah ke GitHub menyertakan file `.sha256`.

## Pemeriksaan UI dan data

- Beranda, Kiblat, dan Pengaturan diperiksa pada lebar 375 piksel CSS. `scrollWidth` dokumen tetap 375 piksel; tidak ada gulir horizontal.
- Kiblat Denpasar menunjukkan 293,8° dari utara sejati. Pratinjau menegaskan lokasi manual memakai titik wilayah dan menyarankan GPS untuk posisi yang lebih spesifik.
- Saat sensor heading tidak tersedia, label sudut menyatakan “dari utara sejati”; ketika sensor aktif, labelnya berubah menjadi “dari arah hadap ponsel”.
- Tema terang, gelap, dan biru diperiksa. Pilihan biru bertahan setelah reload; tema dikembalikan ke terang sesudah pemeriksaan.
- Rasio kontras warna biru yang diperiksa: teks utama 11,38:1, teks sekunder 5,21:1, tab terpilih ponsel 5,81:1, tab terpilih desktop 6,93:1, dan ring fokus 7,58:1.
- Hadis disimpan lokal, dipilih konsisten menurut tanggal lokal, dan memiliki tautan ke sumber. Tidak perlu jaringan untuk menampilkan hadis.
- Tautan masukan Telegram mengarah ke `https://t.me/noutq`. Tidak ada tombol donasi atau alur pembayaran di versi ini.

## Yang belum dibuktikan pada perangkat

Tidak ada ponsel Android atau emulator yang tersambung ke lingkungan build. Karena itu, pratinjau web dan tes otomatis **tidak membuktikan** akurasi magnetometer, geolokasi GPS perangkat, pemutaran adzan saat layar mati, maupun ketepatan alarm di ponsel. Pemilik melaporkan versi 1.0.3 berjalan baik; build 1.0.5 ini masih menunggu uji fisik.

Sebelum mengandalkan pengingat, uji di ponsel:

1. Pasang APK 1.0.5 sebagai pembaruan, lalu periksa lokasi GPS dan kecocokan jadwal daerah.
2. Putar ponsel perlahan di Kiblat, kalibrasi dengan gerak angka delapan, dan coba lagi setelah GPS diperbarui.
3. Ganti tema terang, gelap, dan biru; tutup lalu buka aplikasi dan pastikan pilihan tersimpan.
4. Uji pengingat lima menit serta adzan percobaan, termasuk ketika aplikasi di latar belakang dan layar terkunci.
5. Matikan internet dan pastikan jadwal Bali/Jawa yang sudah tersimpan serta hadis hari ini tetap tampil.

Mode hemat baterai, Jangan Ganggu, force stop, reboot, izin alarm, dan kebijakan tiap merek Android dapat memengaruhi alarm. Waktu tetap perlu dicocokkan dengan jadwal daerah setempat.

## Status platform

- Android APK gratis tersedia melalui GitHub Releases.
- Versi iOS belum tersedia.
- Penerbitan Play Store dan App Store sedang ditunda.
- Fitur donasi tidak disertakan; Saweria dapat ditambahkan kemudian jika pemilik sudah memiliki tautan publik.

## Artefak

- `Teduh-1.0.5.apk`: pemasangan langsung pada Android 7.0 (API 24) atau lebih baru.
- `Teduh-1.0.5.apk.sha256`: checksum APK.
- [Catatan rilis 1.0.5](../releases/1.0.5.md).
