# Draf Kebijakan Privasi Teduh

**Status:** draf untuk ditinjau dan dilengkapi sebelum rilis publik  
**Tanggal draf:** 6 Desember 2026  
**Kontak privasi:** [isi alamat email pengelola]

## Ringkasan

Teduh tidak meminta akun dan tidak memuat iklan atau analitik. Aplikasi menyimpan pilihan lokasi, preferensi, checklist salat, dan hitungan dzikir di perangkat. Teduh menggunakan lokasi untuk memilih wilayah jadwal dan menghitung arah kiblat.

## Informasi lokasi

Jika pengguna memilih lokasi otomatis dan memberi izin, Teduh membaca koordinat perangkat saat aplikasi digunakan. Aplikasi menghitung arah kiblat dan zona waktu di perangkat. Teduh meminta Android Geocoder mengubah koordinat menjadi nama kecamatan atau kota. Geocoder Android atau penyedia layanan perangkat dapat memproses koordinat untuk memberikan nama daerah; ketersediaan pemrosesan jaringan bergantung pada perangkat dan penyedia.

Untuk jadwal, Teduh meminta ID wilayah dan tahun dari Sajadah melalui HTTPS. Permintaan aplikasi ini tidak menyertakan koordinat GPS. Seperti permintaan web biasa, server dapat menerima alamat IP, waktu permintaan, dan User-Agent aplikasi. Teduh tidak memiliki server sendiri dan tidak mengirim koordinat GPS ke server Teduh.

Pengguna juga dapat memilih daerah secara manual tanpa memakai GPS.

## Informasi yang tersimpan di perangkat

Teduh menyimpan pilihan lokasi, pengaturan pengingat, checklist salat, hitungan dzikir, dan cache jadwal di penyimpanan privat aplikasi pada perangkat. Data ini tidak dikirim ke akun atau server Teduh. Aplikasi tidak menambahkan enkripsi sendiri pada data lokal; perlindungan penyimpanan mengikuti sandbox dan fitur keamanan Android pada perangkat. Android backup dimatikan. Data lokal dapat dihapus dengan menghapus data aplikasi atau mencopot pemasangan Teduh.

## Notifikasi dan suara

Jika pengguna mengaktifkannya, Teduh menjadwalkan alarm salat, pengingat lima menit sebelumnya, dan pemutaran rekaman adzan yang dibundel di aplikasi. Android mengelola alarm terjadwal. Rekaman adzan diputar dari penyimpanan aplikasi dan tidak dikirim ke server.

## Dukungan sukarela

Teduh menyediakan pilihan dukungan satu kali melalui Google Play Billing. Google Play memproses pembayaran dan informasi pembayaran sesuai kebijakan Google. Teduh menerima status transaksi dan ID produk untuk menyelesaikan dukungan; token transaksi hanya digunakan sementara untuk menyelesaikan transaksi melalui Google Play, tidak disimpan oleh Teduh, dan tidak dikirim ke server Teduh. Dukungan tidak membuka fitur atau konten tambahan.

## Penyedia layanan

- **Android Geocoder:** membantu mengubah koordinat menjadi nama daerah. Ketersediaan dan pemrosesan jaringan mengikuti perangkat serta layanan Android yang dipakai.
- **Sajadah:** menyediakan tabel jadwal. Teduh meminta jadwal berdasarkan ID wilayah dan tahun melalui HTTPS. Pemrosesan alamat IP dan log permintaan mengikuti kebijakan Sajadah.
- **Kementerian Agama RI:** sumber jadwal yang dirujuk melalui data terbuka Sajadah.
- **Google Play Billing:** memproses pembayaran dukungan satu kali. Data pembayaran ditangani Google Play; Teduh tidak menerima nomor kartu atau detail rekening.

Teduh tidak mengintegrasikan iklan, analitik, atau pelacak. Rekaman adzan yang dibundel diputar dari penyimpanan aplikasi dan tidak diunggah.

## Retensi dan pilihan pengguna

Data aplikasi tetap berada di perangkat sampai pengguna menghapus data aplikasi atau mencopot Teduh. Data yang dikirim ke penyedia Geocoder atau Sajadah diproses mengikuti kebijakan dan masa simpan masing-masing penyedia. Teduh tidak menyimpan detail pembayaran atau token transaksi. Pengguna dapat memilih daerah manual, mencabut izin lokasi, notifikasi, atau alarm melalui Pengaturan Android. Jika izin alarm tepat waktu dicabut, alarm salat tidak dapat dijadwalkan secara presisi.

## Privasi anak

Teduh tidak meminta akun. Pengelola tetap perlu menetapkan target usia dan mengisi deklarasi konten di Google Play Console sebelum mengirim aplikasi untuk ditinjau.

## Perubahan dan kontak

Kebijakan ini dapat diperbarui saat cara kerja Teduh berubah. Untuk pertanyaan atau permintaan privasi, hubungi **[isi alamat email pengelola]**.

