# Laporan QA Teduh 1.0.3

**Tanggal pemeriksaan:** 6 Desember 2026  
**Identitas aplikasi:** `id.teduh.ibadah`, versionCode 4, versionName 1.0.3  
**Status:** kandidat untuk uji pada perangkat Android. Belum dinyatakan siap rilis produksi.

## Pemeriksaan yang lulus

- `npm test`: 16 dari 16 tes JavaScript lulus.
- Android `testDebugUnitTest`: 19 dari 19 tes lulus, termasuk 18 tes logika aplikasi dan 1 tes template Capacitor.
- Android `lintRelease`: 0 error dan 33 peringatan. Peringatan terutama resource template yang tak terpakai, ikon/splash, dan saran pembaruan dependensi.
- Kontras teks sekunder dan aksen yang diaudit setelah koreksi warna: rasio terkecil 4,52:1 pada teks kecil, memenuhi ambang AA 4,5:1. Warna teks tetap memakai hijau zaitun Teduh.
- Tabel jadwal 2026 dan 2027 untuk 124 wilayah Bali/Jawa tersedia offline. Sebanyak 19.220 waktu Oktober 2026 dicocokkan dengan data Sajadah dan EQuran tanpa selisih. Data ini bukan sertifikasi resmi Kemenag.
- APK dan AAB rilis berhasil dibangun dan tanda tangan digitalnya terverifikasi. Metadata paket, nama aplikasi, versi, minSdk 24, dan targetSdk 36 diperiksa.
- Web preview diuji pada lebar ponsel. Screenshot 375 px menunjukkan konten menyesuaikan lebar layar tanpa overflow horizontal yang terlihat. Fokus keyboard terlihat pada tombol `Ubah`; tombol itu membuka dialog dengan Enter dan dialog tertutup dengan Escape. Judul tab dan placeholder waktu juga diperiksa agar konsisten.

## Bukti klik-through UI

- **Beranda:** hitung mundur berjalan; checklist Subuh berpindah 0/5 ke 1/5 lalu kembali 0/5. Tombol jadwal dan navigasi utama berfungsi.
- **Jadwal:** tanggal sebelumnya/berikutnya dan kembali ke hari ini diuji; pengingat Subuh dapat dimatikan dan diaktifkan kembali; pintasan pengaturan membuka halaman Pengaturan.
- **Lokasi dan Pengaturan:** modal lokasi terbuka; pencarian `Denpasar` menampilkan hasil; memilih Denpasar menutup modal dan menampilkan wilayah yang sama. `Perbarui` memberi status selesai dan tabel tersimpan. Toggle 5 menit dan suara diuji mati/hidup. Audio dapat diputar dan dihentikan.
- **Keyboard:** Tab memindahkan fokus ke kontrol dengan ring fokus yang terlihat; Enter mengaktifkan `Ubah`; Escape menutup pemilih lokasi.
- **Pengingat global di web preview:** tombol menjelaskan bahwa pengingat latar belakang tersedia di APK. Web preview sendiri tidak menjadwalkan alarm.
- **Dukung Teduh:** bagian dukungan terlihat di Pengaturan pada preview ponsel, menyatakan sifat sukarela dan tidak menjanjikan fitur berbayar. Tautan pembayaran eksternal tidak ditampilkan. Plugin native berhasil dikompilasi dengan Google Play Billing Library 9.1.0; kode menyiapkan pemuatan harga dinamis dan empat ID produk satu kali. Katalog dan transaksi nyata belum diuji.
- **Kiblat:** untuk Kota Denpasar sudut 293,8° dan jarak 8.873 km ditampilkan. Saat sensor kompas tidak tersedia, pesan fallback menyatakan sudut tetap dihitung dari utara sejati.
- **Dzikir:** pilihan dzikir berubah; hitungan naik; reset menampilkan konfirmasi; setelah uji, hitungan dikembalikan ke 0 dan Subhanallah dipilih.
- **Scroll dan idle:** halaman beranda/jadwal tidak menampilkan pesan waktu salat tidak tersedia ketika digulir atau didiamkan. Tabel tersimpan tetap terlihat saat offline untuk wilayah yang dibundel.

## Batas tes perangkat Android dan pembayaran

Tidak ada HP Android fisik yang terhubung. Emulator yang tersedia adalah biner x86_64 pada host ARM64 dan gagal memulai akselerasi HVF. Karena itu kontrol native berikut belum dapat dibuktikan dari runtime Android:

- Izin notifikasi dan izin `Alarm & pengingat` setelah instalasi baru.
- Notifikasi dan adzan ketika layar terkunci atau aplikasi tertutup.
- Alarm saat perangkat memulai ulang, jam/zona waktu berubah, hemat baterai aktif, atau Jangan Ganggu aktif.
- Pemutaran adzan pada volume alarm dan perilaku penghentian dari notifikasi.
- Sensor kompas dan penentuan nama daerah oleh Android Geocoder pada berbagai perangkat.
- Pembelian, pembatalan, pengakuan pembayaran, dan transaksi tertunda Google Play Billing. Play Console, produk donasi, akun license tester, serta perangkat Android tidak tersedia untuk pengujian ini. Menu menampilkan status belum aktif sampai produk di Play Console tersedia.

Sebelum mengandalkan pengingat, pasang APK pada HP Android dan jalankan tombol `Coba pengingat` serta `Coba alarm adzan` dari Pengaturan. Izin alarm tepat waktu perlu diberikan oleh pengguna pada Android baru; perilaku hemat baterai juga berbeda antar-merek.

## Pekerjaan sebelum rilis Google Play

- Lengkapi alamat email pengelola pada draf kebijakan privasi.
- Tinjau kebijakan, terbitkan pada URL HTTPS publik, lalu tambahkan tautan kebijakan di dalam aplikasi. Tautan ini belum ada pada build 1.0.3.
- Isi Data safety, target usia, rating konten, dan listing di Play Console.
- Buat produk satu kali dengan ID `teduh_tip_5000`, `teduh_tip_10000`, `teduh_tip_25000`, dan `teduh_tip_50000`, lalu uji seluruh alur lewat internal testing. Pembayaran belum siap digunakan sampai langkah ini selesai.
- Jalankan closed test sesuai jenis dan usia akun Developer, kumpulkan masukan, perbaiki masalah yang ditemukan, dan tinjau hasil pre-launch report.
- Cadangkan upload key dan kata sandinya secara aman. Kunci signing berada di `work/signing` pada mesin build dan tidak disertakan dalam arsip sumber.

## Antislop Delivery Gate

**Design Read:** bagian dukungan pada Pengaturan Teduh untuk pengguna Android Indonesia, dengan bahasa visual editorial hijau yang tenang. Dials: **ENERGY 2 / RHYTHM 2 / MOTION 1**. Dukungan diletakkan sesudah pengingat, tanpa item navigasi baru atau pop-up, supaya tidak menyela penggunaan ibadah. Baris nominal mengambil harga dari Play dan tidak menampilkan hadiah.

### Hard Gate

- R-02 PASS: copy dukungan baru tidak memakai em dash; sumber UI diperiksa.
- R-03 PASS: preview ponsel 375 px dan screenshot bagian dukungan tidak menunjukkan overflow horizontal.
- R-17 PASS: tidak ada angka statistik atau klaim hasil pada bagian dukungan.
- R-18 PASS: tidak ada testimoni atau profil pengguna rekaan.
- R-23 PASS: tidak dibuat aset visual atau item navigasi baru untuk fitur ini.
- R-24 PASS: tidak ada tautan navigasi baru; Google Play dipanggil melalui plugin native.
- R-25 PASS: copy baru memakai warna `note`/`fineprint` yang telah diaudit, minimum 4,52:1.
- R-26 PASS: tombol coba lagi memuat ulang katalog; nominal memanggil Google Play Billing; keduanya memiliki state disabled.
- R-27 PASS: UI menyediakan state memeriksa katalog, katalog tersedia, dan produk belum aktif.
- R-28 PASS: tidak ada FAQ baru.
- R-32 PASS: kontrol nominal dan coba lagi berupa tombol native dengan ring fokus; Tab, Enter, dan Escape sudah diuji pada preview aplikasi.
- R-33 PASS: perubahan ditulis langsung di sumber JavaScript dan Java; tidak ada skrip yang menambal file UI.
- R-34 PASS: aplikasi tidak memiliki toggle tema.
- R-35 PASS: APK/AAB dibangun dan pratinjau Pengaturan dibuka pada ponsel; kontrol yang muncul di preview sudah melalui klik-through. Checkout belum dapat ditampilkan karena produk Play belum dibuat, sesuai batas tes di atas.
- R-36 PASS: copy tidak menjanjikan keamanan, performa, kepatuhan, atau hasil yang belum dibuktikan.
- R-37 PASS: arah visual Teduh yang hijau, tenang, dan personal dipertahankan; dials dicatat di bagian Design Read.
- R-38 PASS: label belum aktif dan kebutuhan produk Play ditampilkan secara jujur; tidak ada fitur atau kanal donasi rekaan.
- R-39 PASS: kontrol baru memakai elemen button, nama aksesibel, cursor pointer, hover, active, disabled, dan focus-visible; dokumen tetap memiliki `lang`, judul, landmark, dan zoom.
- R-40 PASS: tidak ada media atau skrip pihak ketiga baru dan tidak ada angka performa yang diklaim; katalog async hanya muncul di Pengaturan.

### Purpose Gate

- R-01 PASS: gradasi yang sudah ada hanya memberi kedalaman pada ilustrasi lengkung masjid, sesuai motif Teduh.
- R-04 PASS: ikon navigasi adalah path khusus yang mewakili fungsi; simbol ✳ dipakai sebagai identitas Teduh dan penanda renungan.
- R-06 PASS: Manrope dipertahankan untuk bentuk huruf yang ramah dan mudah dibaca pada layar kecil.
- R-07 PASS: tidak ada grid dekoratif.
- R-08 PASS: panah hanya muncul pada kartu alat untuk menandai perpindahan ke alat lain.
- R-09 PASS: label waktu salat berikutnya menyampaikan status nyata; tidak ada badge dekoratif pada menu dukungan.
- R-10 PASS: blur kaca dipakai terbatas pada navigasi bawah dan backdrop dialog agar konten di belakang tetap terbaca.
- R-12 PASS: bayangan hanya memisahkan navigasi tetap dari konten yang bergulir.
- R-13 PASS: tidak ada glow.
- R-14 PASS: Pengaturan memakai baris informasi karena tugasnya memilih preferensi, bukan kartu fitur seragam.
- R-19 PASS: bagian dukungan tidak menambahkan animasi; gerak pembuka yang ada menghormati `prefers-reduced-motion`.
- R-22 PASS: ilustrasi lengkung masjid di beranda dibuat untuk konteks ibadah, bukan ilustrasi generik.

### Liveliness

- ENERGY / RHYTHM / MOTION PASS: 2 / 2 / 1 dicatat di Design Read dan sesuai hierarki halaman Pengaturan.
- Konsistensi dials PASS: heading, baris pilihan, dan state bantuan tetap tenang tanpa motion tambahan.
- Focal point PASS: judul halaman dan judul kelompok menjelaskan fokus layar.
- Whitespace PASS: jarak antar kelompok memisahkan lokasi, pengingat, dan dukungan.
- Accent PASS: forest/lime Teduh dipertahankan pada momen utama, bukan diulang di setiap baris.
- Identity motif PASS: simbol ✳, lengkung mihrab, dan suara copy Teduh sudah ada di beberapa layar.
- Design Read PASS: arah visual dan dials ditetapkan sebelum pemolesan akhir bagian dukungan.

### Craftsmanship and Quality Locks

- C-1 PASS: setiap pilihan visual mengikuti palet dan hirarki Teduh yang sudah ada.
- C-2 PASS: semua kontrol baru memuat ulang katalog atau memulai alur Google Play; tidak ada tombol tanpa aksi.
- C-3 PASS: kelompok dukungan menjawab cara pengguna membantu biaya pengembangan.
- C-4 PASS: preview ponsel dan state web sudah diperiksa; tema gelap tidak ditawarkan. Alur transaksi native tetap menunggu produk Play untuk uji perangkat.
- C-5 PASS: tidak ada klaim pelanggan, statistik, atau keunggulan yang dibuat-buat.
- R-05 PASS: ritme layar berbeda sesuai isi, tanpa bento grid, pricing tiers, atau dashboard template.
- R-11 PASS: radius berbeda antara navigasi, kartu, dialog, dan baris.
- R-15 PASS: CTA memakai label spesifik seperti “Coba lagi”, bukan CTA generik pemasaran.
- R-16 PASS: tidak ada buzzword AI atau jargon pemasaran.
- R-20 PASS: ilustrasi masjid, jadwal Indonesia, dan bahasa Teduh memberi identitas yang tidak tertukar dengan aplikasi produktivitas umum.
- R-21 PASS: tema terang mengikuti kertas hangat dan warna hijau Teduh; tidak ada tema gelap paksa.
- R-29 PASS: sistem warna memisahkan netral kertas/tinta, forest, lime sebagai aksen, dan peach pada ilustrasi.
- R-30 PASS: tata letak dan visual tidak menyalin antarmuka produk populer.
- R-31 PASS: alasan penempatan, warna, tipografi, jarak, dan ikon dicatat dalam Design Read dan laporan ini.

## Artefak

- `Teduh-1.0.3.apk`: pemasangan langsung pada Android.
- `Teduh-1.0.3.aab`: paket untuk Play Console.
- `Teduh-source.zip`: kode sumber, aset, jadwal, dan petunjuk build.
- File `.sha256`: checksum setiap paket.
