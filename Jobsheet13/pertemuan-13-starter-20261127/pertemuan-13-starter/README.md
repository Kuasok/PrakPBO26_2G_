# Pertemuan 13 - Starter (Database dengan JDBC dan MySQL)

Isi:
- `dbperpus.sql` : skema + data awal untuk MySQL/MariaDB bawaan XAMPP.
- `src/backend/` : Kategori.java (dengan toString) dan Buku.java, versi memori dari Pertemuan 12.
- `src/frontend/TestBackend.java` : program uji dari Pertemuan 12.
- `cadangan-pertemuan-12/frontend/` : FrmKategori.java dan FrmBuku.java (versi akhir Pertemuan 12).

Cara pakai:
1. Start MySQL (dan Apache) di XAMPP Control Panel.
2. Buka http://localhost/phpmyadmin > tab Import > pilih `dbperpus.sql` > Import.
3. Unduh MySQL Connector/J (Platform Independent, ZIP) dari dev.mysql.com/downloads/connector/j.
4. Lanjutkan proyek `perpustakaan-gui` dari Pertemuan 12 dan ikuti jobsheet mulai Langkah 1.

PENTING: salin hanya berkas yang BELUM Anda miliki dari Pertemuan 12. Jangan menimpa berkas hasil pekerjaan Anda sendiri.
Folder `cadangan-pertemuan-12` hanya untuk mahasiswa yang tertinggal, bukan pengganti pengerjaan Pertemuan 12.
Form di folder cadangan berupa kode Java biasa (tanpa berkas .form), sehingga tidak dapat diubah lewat jendela Design Matisse.

Catatan: user root tanpa password hanya untuk praktikum, bukan untuk produksi.
Mengimpor ulang `dbperpus.sql` mengembalikan data ke kondisi awal (tabel dihapus dan dibuat ulang).
