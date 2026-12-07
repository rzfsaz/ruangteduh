# Pemeriksaan Teduh 1.0.8

## Perataan UI

- Pada viewport 375 dan 320 piksel, pusat kelima SVG waktu salat berimpit dengan pusat kartunya; penyimpangan maksimum kurang dari 0,01 piksel dalam pengukuran browser.
- Tombol tutup dialog berukuran 44 × 44 piksel. Dua garis pembentuk × bertemu pada titik pusat tombol. Dialog lokasi diperiksa pada tema biru.
- Pada tema terang, gelap, dan biru, kelima ikon tetap terpusat dan tidak ada overflow horizontal pada viewport 320 piksel.

## Uji aplikasi dan paket

- `npm test`: 22 uji lulus, termasuk waktu salat, jadwal offline Bali–Jawa, dan arah kiblat.
- `npm run android:sync` berhasil.
- `:app:testDebugUnitTest :app:lintRelease :app:assembleRelease` berhasil dengan JDK 21.
- APK bertanda tangan valid untuk skema v2 dan v3. `id.teduh.ibadah`, versionCode 9, versionName 1.0.8; sertifikat SHA-256 sama dengan versi 1.0.7.
- CSS dan JavaScript di dalam APK cocok byte demi byte dengan hasil build yang diperiksa. Android Lint: 0 error, 33 peringatan.
- APK 1.0.8 dipasang di atas 1.0.6 pada HP Android 13 tanpa menghapus data. Aplikasi terbuka normal; lima ikon salat dan tombol × pada dialog lokasi terlihat terpusat di layar perangkat.
- Notifikasi percobaan diterima oleh Android setelah 10 detik. Alarm adzan percobaan dijalankan saat aplikasi di latar belakang; Android menampilkan notifikasi adzan, memulai `AdhanService`, dan memberi fokus audio `USAGE_ALARM`. Tombol “Hentikan adzan” menghentikan layanan.
- Pengingat jadwal asli “5 menit menuju Maghrib” tercatat oleh Android pada 18.26.00 WITA untuk jadwal Maghrib 18.31 WITA di perangkat uji.
- Alarm Maghrib asli memulai `AdhanService` pada 18.31.00 dan mencatat notifikasi “Waktunya salat Maghrib” pada 18.31.00,062 WITA. Android kembali memberi fokus audio `USAGE_ALARM`.
- Layar Kiblat terbuka dan menampilkan jarum saat sensor aktif. Pemilik memutar ponsel dalam keadaan datar dan melaporkan arah serta geraknya sesuai di lokasi tersebut.

Pemilik mengonfirmasi suara adzan terdengar pada alarm Maghrib asli. Perilaku sensor dan penghemat baterai di model HP lain belum diuji.
