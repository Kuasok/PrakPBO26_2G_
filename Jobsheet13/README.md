# Jobsheet 13 — Database dengan JDBC dan MySQL

Berbasis pada PDF `Pertemuan 13 - Database dengan JDBC dan MySQL.pdf` dan starter
`pertemuan-13-starter-20261127/pertemuan-13-starter` (skema `dbperpus.sql`, backend memori
versi Pertemuan 12, serta cadangan form Pertemuan 12).

Isi pengerjaan:

1. **Langkah 1** — database `dbperpus` dibuat dari `dbperpus.sql`; uji `JOIN` buku-kategori
   tersimpan di `out/query-join.txt`
2. **Langkah 2** — `backend/DBHelper.java` (satu-satunya tempat konfigurasi koneksi) dan
   `frontend/TestKoneksi.java`; output di `out/testkoneksi.txt`
3. **Langkah 3** — `backend/Kategori.java`: `fromRow()`, `query()`, `getById()`, `getAll()`,
   `search()` membaca dari MySQL; `TestBackend` menghasilkan output yang sama seperti
   Pertemuan 12 (`out/testbackend.txt`)
4. **Langkah 4** — `Kategori.save()` (INSERT dengan generated key / UPDATE) dan `delete()`
5. **Langkah 5** — `FrmKategori.btnHapusActionPerformed` menangkap `RuntimeException` dan
   menampilkan dialog ketika kategori masih dipakai buku (foreign key)
6. **Tugas mandiri** — `backend/Buku.java` memakai `JOIN`; API publik tidak berubah dan
   `FrmBuku` tidak diubah

Struktur direktori:

```text
Jobsheet13/
├── pertemuan-13-starter-20261127/pertemuan-13-starter/
│   ├── src/backend/      # DBHelper, Kategori (database), Buku (database + JOIN)
│   ├── src/frontend/     # TestBackend, TestKoneksi, FrmKategori, FrmBuku
│   ├── out/              # bukti output terminal dan query database
│   └── dbperpus.sql      # skema + data awal
├── lib/                  # mysql-connector-j-9.1.0.jar
├── img/                  # bukti screenshot form dan dialog
├── laporan.md            # laporan lengkap (kode, output, jawaban tugas)
└── README.md
```

## Cara menjalankan

Di NetBeans: lanjutkan proyek **perpustakaan-gui** dari Pertemuan 12 (atau buat proyek baru,
salin `src/backend` dan `src/frontend`), lalu klik kanan **Libraries > Add JAR/Folder** dan
pilih `lib/mysql-connector-j-9.1.0.jar`. Jalankan **Run File (Shift+F6)** pada
`TestKoneksi.java`, `TestBackend.java`, `FrmKategori.java`, atau `FrmBuku.java`.

Persiapan database: nyalakan MySQL/MariaDB (XAMPP), impor `dbperpus.sql` lewat phpMyAdmin
(tab Import), dengan pengguna `root` tanpa kata sandi sesuai `DBHelper`.

Tanpa NetBeans:

```bash
cd Jobsheet13/pertemuan-13-starter-20261127/pertemuan-13-starter
mkdir -p build
javac -cp ../../lib/mysql-connector-j-9.1.0.jar -d build $(find src -name "*.java")
java -cp build:../../lib/mysql-connector-j-9.1.0.jar frontend.TestKoneksi
java -cp build:../../lib/mysql-connector-j-9.1.0.jar frontend.TestBackend
java -cp build:../../lib/mysql-connector-j-9.1.0.jar frontend.FrmKategori
java -cp build:../../lib/mysql-connector-j-9.1.0.jar frontend.FrmBuku
```

> Diuji dengan OpenJDK 27, MariaDB 11.8 (kompatibel MySQL), dan MySQL Connector/J 9.1.0.
> Bukti isi tabel database disimpan sebagai output query di `out/` karena lingkungan
> pengujian tidak memakai phpMyAdmin; screenshot phpMyAdmin dapat diambil ulang saat
> menjalankan XAMPP di komputer praktikum.
