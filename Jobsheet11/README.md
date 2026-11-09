# Jobsheet 11 — SOLID Principle dan Collections

Berbasis pada PDF `Pertemuan 11 - SOLID Principle dan Collections dengan baseline.pdf` dan
proyek starter `pertemuan-11-starter/bank-mini-pertemuan-11-starter`, yang sudah berisi
baseline Bank Mini (Langkah 1–3) dan dikembangkan pada jobsheet ini.

Isi pengerjaan:

1. **Langkah 3 — baseline**: `Customer`, `InsufficientBalanceException`, `Account`,
   `InterestBearing`, `SavingsAccount`, `CheckingAccount`, `Bank` berbasis `Account[]`, `Main`
2. **Langkah 4 — Collections**: `Bank` memakai `LinkedHashMap<String, Account>`; `Bank()`
   tanpa parameter kapasitas
3. **Langkah 5 — SRP + enum**: `TransactionType`, `Transaction`, riwayat di `Account`,
   `Bank.printHistory()`
4. **Langkah 6 — DIP**: `AccountRepository`, `InMemoryAccountRepository`, `Bank` bergantung
   pada interface
5. **Langkah 7 — verifikasi**: OCP (tanpa nama kelas konkret di `Account`/`Bank`), LSP (satu
   `monthlyFee()` menghasilkan 0.0 dan 15000.0), ISP (`InterestBearing` hanya di
   `SavingsAccount`)
6. **Tugas mandiri**: `BusinessAccount` (saldo minimum Rp 1.000.000, tanpa bunga, biaya 0)

Struktur direktori:

```text
Jobsheet11/
├── pertemuan-11-starter/
│   └── bank-mini-pertemuan-11-starter/
│       ├── pom.xml
│       ├── src/main/java/id/ac/polinema/   # seluruh kelas
│       └── out/                            # bukti output tiap langkah
├── laporan.md                              # laporan lengkap (kode, output, jawaban tugas)
└── README.md
```

## Cara kompilasi dan menjalankan

Maven tidak tersedia di lingkungan praktikum, sehingga dipakai `javac` seperti pada catatan
jobsheet:

```bash
cd Jobsheet11/pertemuan-11-starter/bank-mini-pertemuan-11-starter
mkdir -p build
javac -d build $(find src -name "*.java")
java -cp build id.ac.polinema.Main
```

> Catatan: bukti output tersimpan di `out/` — `langkah3.txt` (baseline seven baris),
> `langkah4.txt`, `langkah5.txt` (+ riwayat A003), `langkah6.txt`, `tugas.txt`, dan
> `verifikasi-langkah7.txt` (hasil `grep` checkpoint OCP/LSP/ISP serta `diff` antar langkah).
> Setiap langkah dijalankan berurutan; output Langkah 4 dan 6 wajib identik dengan langkah
> sebelumnya, dan hal itu dibuktikan dengan `diff`.
>
> Proyek diuji dengan OpenJDK 27 (`javac 27`). Kode hanya memakai fitur yang stabil sejak
> Java 17, sehingga checkpoint jobsheet tetap tercapai.
