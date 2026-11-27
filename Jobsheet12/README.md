# Jobsheet 12 — GUI dan Event Handling (Java Swing)

Berbasis pada PDF `Pertemuan 12 - GUI dan Event Handling.pdf` dan starter
`pertemuan-12-starter-20261120/pertemuan-12-starter` (package `backend` berisi `Kategori` dan
`Buku`).

Isi pengerjaan:

1. **Langkah 1** — `frontend/TestBackend.java`: memanggil backend tanpa GUI, output disimpan di
   `out/testbackend.txt`
2. **Langkah 2–3** — `frontend/FrmKategori.java`: form `JFrame` (3 label, 3 text field, 3
   tombol, tabel) dan pengisian `JTable` lewat `DefaultTableModel`
3. **Langkah 4** — handler `btnSimpan` (validasi + simpan/ubah) dan `btnTambahBaru`
4. **Langkah 5** — handler `tblKategori` (`MouseEvent`), `btnHapus` (konfirmasi), dan `btnCari`
5. **Tugas mandiri** — `frontend/FrmBuku.java`: CRUD buku dengan `JComboBox` kategori; tambahan
   `toString()` pada `Kategori`

Struktur direktori:

```text
Jobsheet12/
├── pertemuan-12-starter-20261120/pertemuan-12-starter/
│   ├── src/backend/      # Kategori (starter + toString), Buku (tidak diubah)
│   ├── src/frontend/     # TestBackend, FrmKategori, FrmBuku
│   └── out/              # bukti output terminal
├── img/                  # bukti screenshot form dan dialog
├── laporan.md            # laporan lengkap (kode, output, jawaban tugas)
└── README.md
```

## Cara menjalankan

Di NetBeans: buat proyek **Java with Ant > Java Application** tanpa main class (sesuai
Langkah 1), salin `src/backend` dan `src/frontend`, lalu **Run File (Shift+F6)** pada
`FrmKategori.java` atau `FrmBuku.java`.

Tanpa NetBeans:

```bash
cd Jobsheet12/pertemuan-12-starter-20261120/pertemuan-12-starter
mkdir -p build
javac -d build $(find src -name "*.java")
java -cp build frontend.TestBackend
java -cp build frontend.FrmKategori
java -cp build frontend.FrmBuku
```

> Form ditulis dengan struktur khas Matisse (`initComponents()` + listener anonim +
> `GroupLayout`) sehingga tetap bisa dibuka di tab Design NetBeans; seluruh logika berada di
> luar `initComponents()`. Proyek diuji dengan OpenJDK 27 (`javac 27`).
