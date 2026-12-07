# Pemeriksaan Teduh 1.0.7

## Kiblat

- Arah matematis ke Ka’bah diuji untuk beberapa lintang dan bujur. Untuk Denpasar, hasil pratinjau 293,8° dari utara sejati.
- Kompas Android memakai rotation vector, menyesuaikan orientasi layar, dan menambahkan deklinasi magnetik. Jarum hanya aktif untuk akurasi sensor sedang/tinggi dan kemiringan maksimal 45°.
- Uji logika melewati 0° memastikan gerak 359° ke 1° menjadi 2°, bukan hampir satu putaran. Penunjuk disetel ulang saat elemen kompas digambar ulang.
- Pratinjau tanpa sensor menampilkan sudut numerik dan menyembunyikan jarum; label “dari utara sejati” terlihat. Pada lebar viewport 375 piksel, dokumen tidak meluap.

## Build

- `npm test`: 22 lulus, termasuk validasi jadwal 124 wilayah Bali–Jawa untuk 2026–2027.
- `npm run android:sync` berhasil.
- `:app:testDebugUnitTest :app:lintRelease :app:assembleRelease` berhasil dengan JDK 21. Lint: 0 error, 33 peringatan yang sudah ada pada resource dan konfigurasi proyek.
- APK rilis ditandatangani dengan sertifikat yang sama seperti rilis sebelumnya dan diverifikasi dengan `apksigner`.

Sensor kompas dan alarm di HP fisik tidak tersedia dalam lingkungan build. Arah akhir perlu diuji pada HP pemilik di lokasi yang diketahui sebelum dipakai sebagai satu-satunya acuan.
