# LAPORAN JOBSHEET 13 — DATABASE DENGAN JDBC DAN MYSQL

## Identitas

- **Nama** : Muhammad Ferdi Afiyanto
- **NIM** : 254107020122
- **Kelas** : 2G
- **Mata Kuliah** : Praktikum Pemrograman Berbasis Objek
- **Pertemuan** : 13
- **Materi** : Database dengan JDBC dan MySQL

Proyek yang dikerjakan adalah `perpustakaan-gui` pada folder
`Jobsheet13/pertemuan-13-starter-20261127/pertemuan-13-starter/`. Form `FrmKategori` dan
`FrmBuku` berasal dari hasil Pertemuan 12 dan **tidak dibuat ulang**. Yang berubah adalah isi
method backend: `Kategori` dan `Buku` kini membaca dan menulis ke database `dbperpus`, bukan ke
`ArrayList` statis. Satu-satunya perubahan pada form adalah penanganan error foreign key pada
`btnHapusActionPerformed` di `FrmKategori` (Langkah 5), sesuai jobsheet.

## Catatan pengerjaan

- Database dijalankan sebagai server MySQL-kompatibel (MariaDB 11.8) dan diimpor dari
  `dbperpus.sql` bawaan starter. Skema serta data awal tidak diubah.
- Driver yang dipakai adalah **MySQL Connector/J 9.1.0** (`lib/mysql-connector-j-9.1.0.jar`),
  ditambahkan ke classpath saat kompilasi dan eksekusi. Di NetBeans, JAR yang sama ditambahkan
  lewat **Libraries > Add JAR/Folder**.
- Seluruh kode dikompilasi dengan **OpenJDK 27** tanpa error.
- Bukti output program dan isi tabel disimpan di `out/`:

| Berkas | Isi |
|---|---|
| `out/testkoneksi.txt` | Output `TestKoneksi` (Langkah 2) |
| `out/testbackend.txt` | Output `TestBackend` setelah backend pindah ke MySQL (Langkah 3) |
| `out/query-join.txt` | Hasil query `JOIN` buku-kategori (Langkah 1) |
| `out/tabel-kategori.txt` | Isi tabel `kategori` setelah impor |
| `out/tabel-buku.txt` | Isi tabel `buku` setelah impor |

Tangkapan layar di `img/` diambil dari form yang benar-benar berjalan dan terhubung ke database.
Karena lingkungan pengujian tidak memakai phpMyAdmin, isi tabel database dibuktikan lewat output
query SQL di atas, bukan tangkapan layar phpMyAdmin.

---

# 1. Tujuan

1. Menjelaskan pemetaan class ke tabel, object ke baris, atribut ke kolom, dan relasi antarobjek
   ke foreign key.
2. Membuat database dan tabel MySQL dari skrip SQL, lalu memeriksa isinya.
3. Menghubungkan Java ke MySQL dengan JDBC (Connector/J) lewat class `DBHelper`.
4. Menjalankan query baca dan tulis dengan `PreparedStatement` dan `ResultSet`, termasuk
   mengambil id auto-increment.
5. Mengganti backend memori Pertemuan 12 dengan backend database tanpa mengubah kode form.
6. Menangani kegagalan database (pelanggaran foreign key) dan menyampaikannya ke pengguna lewat
   dialog.
7. Mengidentifikasi penerapan konsep OOP (interface, encapsulation, exception, abstraction)
   pada kode akses database.

# 2. Dasar Teori Singkat

### Tabel, primary key, dan foreign key

Database relasional menyimpan data dalam tabel: kolom adalah jenis data, baris adalah satu data.
`kategori.idkategori` adalah **primary key** dengan `AUTO_INCREMENT`, sehingga MySQL mengisi id
1, 2, 3, dan seterusnya. `buku.idkategori` adalah **foreign key** yang merujuk
`kategori.idkategori`. Aturan ini membuat MySQL menolak buku dengan kategori yang tidak ada,
sekaligus menolak penghapusan kategori yang masih dipakai buku.

Pemetaan dunia Java ke dunia database pada jobsheet ini:

| Dunia Java (OOP) | Dunia database |
|---|---|
| Class `Kategori` | Tabel `kategori` |
| Object `new Kategori(...)` | Satu baris tabel `kategori` |
| Atribut `nama`, `keterangan` | Kolom `nama`, `keterangan` |
| Atribut `idkategori` | Primary key `idkategori` |
| `Buku` memiliki `Kategori` (composition) | Kolom foreign key `buku.idkategori` |

### JDBC: Connection, PreparedStatement, ResultSet

JDBC adalah cara standar Java berbicara dengan database. Alurnya: minta `Connection`, siapkan
perintah dengan `PreparedStatement`, jalankan, lalu bila perintahnya `SELECT`, baca hasilnya
baris demi baris lewat `ResultSet`. `Connection`, `PreparedStatement`, dan `ResultSet` adalah
**interface** dari `java.sql`; class aslinya milik driver MySQL dan tidak pernah dibuat dengan
`new` oleh kode aplikasi. `DriverManager.getConnection(...)` bertindak sebagai **factory**.

### PreparedStatement dan tanda tanya

`PreparedStatement` memuat SQL dengan `?` sebagai tempat nilai, diisi lewat `setInt(posisi,
nilai)` atau `setString(posisi, nilai)`. Posisi dimulai dari 1. Nilai dikirim terpisah dari
perintah, sehingga selalu diperlakukan sebagai data — bukan sebagai potongan SQL. Ini
menghindari SQL rusak karena tanda petik dan menghindari SQL injection.

### Generated key dan exception

`INSERT`, `UPDATE`, dan `DELETE` dijalankan dengan `executeUpdate()`. Pada `INSERT`, id baru
dibuat MySQL. Dengan opsi `Statement.RETURN_GENERATED_KEYS`, id itu dapat dibaca dari
`getGeneratedKeys()` dan ditulis kembali ke object. `SQLException` adalah checked exception,
sehingga ditangkap lalu dilempar ulang sebagai `RuntimeException` dengan `e` sebagai cause. Tanda
tangan method tidak berubah, jadi form lama tetap dapat dikompilasi, sedangkan detail asli tetap
tersedia lewat `getCause()`.

### JOIN

`Buku` memiliki object `Kategori`, sedangkan di database keduanya berada di tabel berbeda.
`SELECT ... FROM buku b JOIN kategori k ON b.idkategori = k.idkategori` menggabungkan baris buku
dengan baris kategori yang bersesuaian, sehingga satu baris hasil dapat diubah menjadi object
`Buku` yang sudah berisi object `Kategori`.

# 3. Struktur Proyek

```text
Jobsheet13/
├── pertemuan-13-starter-20261127/
│   └── pertemuan-13-starter/
│       ├── dbperpus.sql              # skema + data awal (dari starter)
│       ├── src/backend/
│       │   ├── DBHelper.java          # Langkah 2: konfigurasi koneksi
│       │   ├── Kategori.java          # Langkah 3–4: baca/tulis database
│       │   └── Buku.java              # Tugas: JOIN kategori
│       ├── src/frontend/
│       │   ├── TestKoneksi.java       # Langkah 2
│       │   ├── TestBackend.java       # dari Pertemuan 12, tidak diubah
│       │   ├── FrmKategori.java       # dari Pertemuan 12 + try-catch hapus
│       │   └── FrmBuku.java           # dari Pertemuan 12, tidak diubah
│       └── out/                       # bukti output terminal dan query
├── lib/mysql-connector-j-9.1.0.jar
├── img/                               # bukti screenshot
└── laporan.md
```

Kompilasi dan eksekusi tanpa NetBeans (dipakai saat memeriksa hasil):

```bash
cd Jobsheet13/pertemuan-13-starter-20261127/pertemuan-13-starter
mkdir -p build
javac -cp ../../lib/mysql-connector-j-9.1.0.jar -d build $(find src -name "*.java")
java -cp build:../../lib/mysql-connector-j-9.1.0.jar frontend.TestKoneksi
java -cp build:../../lib/mysql-connector-j-9.1.0.jar frontend.TestBackend
java -cp build:../../lib/mysql-connector-j-9.1.0.jar frontend.FrmKategori
java -cp build:../../lib/mysql-connector-j-9.1.0.jar frontend.FrmBuku
```

Di NetBeans, form dijalankan dengan **Run File (Shift+F6)**, karena proyek dibuat tanpa main
class pada Pertemuan 12. Kedua form tetap menyediakan `main()` sendiri agar bisa dijalankan
langsung dari terminal.

---

# 4. Langkah 1 — Membuat Database dan Tabel

`dbperpus.sql` dari starter diimpor ke server MySQL/MariaDB. Skrip membuat database `dbperpus`,
tabel `kategori` dan `buku` bermesin InnoDB, lalu mengisi tiga kategori dan tiga buku:

```sql
CREATE TABLE kategori (
    idkategori INT AUTO_INCREMENT PRIMARY KEY,
    nama       VARCHAR(100) NOT NULL,
    keterangan VARCHAR(255) NOT NULL DEFAULT ''
) ENGINE=InnoDB;

CREATE TABLE buku (
    idbuku     INT AUTO_INCREMENT PRIMARY KEY,
    idkategori INT NOT NULL,
    judul      VARCHAR(200) NOT NULL,
    penerbit   VARCHAR(100) NOT NULL DEFAULT '',
    penulis    VARCHAR(100) NOT NULL DEFAULT '',
    FOREIGN KEY (idkategori) REFERENCES kategori (idkategori)
) ENGINE=InnoDB;
```

Setelah impor, query `JOIN` yang diminta jobsheet dijalankan:

```sql
SELECT b.judul, k.nama FROM buku b JOIN kategori k ON b.idkategori = k.idkategori;
```

Output yang dihasilkan (disalin ke `out/query-join.txt`):

```text
judul            nama
Timun Mas        Novel
Aljabar Linier   Referensi
Bintang Terang   Novel
```

Isi kedua tabel juga diperiksa (`out/tabel-kategori.txt` dan `out/tabel-buku.txt`):

```text
idkategori  nama       keterangan
1           Novel      Koleksi buku novel
2           Referensi  Buku referensi ilmiah
3           Komik      Komik anak-anak

idbuku  idkategori  judul            penerbit      penulis
1       1           Timun Mas        Elex Media    Bang Supit
2       2           Aljabar Linier   Springer      Alex Baldwin
3       1           Bintang Terang   Erlangga      Mat Sewoot
```

✅ Checkpoint Langkah 1 tercapai: database `dbperpus` memiliki dua tabel (kategori 3 baris, buku
3 baris), dan query `JOIN` menghasilkan tiga baris yang sama dengan jobsheet.

---

# 5. Langkah 2 — Menghubungkan Java ke MySQL (JDBC)

## 5.1 `DBHelper.java`

URL, pengguna, dan kata sandi hanya ditulis di satu tempat:

```java
package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBHelper {
    private static final String URL = "jdbc:mysql://localhost:3306/dbperpus";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
```

## 5.2 `TestKoneksi.java`

```java
package frontend;

import backend.DBHelper;
import java.sql.Connection;
import java.sql.SQLException;

public class TestKoneksi {
    public static void main(String[] args) {
        try (Connection con = DBHelper.getConnection()) {
            System.out.println("Koneksi berhasil ke database: " + con.getCatalog());
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
    }
}
```

Output `java -cp build:../../lib/mysql-connector-j-9.1.0.jar frontend.TestKoneksi` (disalin ke
`out/testkoneksi.txt`):

```text
Koneksi berhasil ke database: dbperpus
```

Pembahasan:

- `try (Connection con = ...)` adalah **try-with-resources**. Java menutup `con` otomatis di
  akhir blok, baik berhasil maupun error, sehingga koneksi tidak bocor. Syaratnya `Connection`
  mengimplementasikan interface `AutoCloseable`.
- Setiap pemanggilan `getConnection()` membuka koneksi baru. Sederhana dan aman dipahami, tetapi
  lebih lambat daripada memakai ulang koneksi (connection pool).
- Karena semua pengaturan ada di `DBHelper`, perubahan port atau kata sandi hanya menyentuh satu
  berkas.

✅ Checkpoint Langkah 2 tercapai: output `Koneksi berhasil ke database: dbperpus`.

---

# 6. Langkah 3 — Membaca Data (`getAll`, `getById`, `search`)

Data memori (`DATA`, `nextId`, blok `static`, dan `copy()`) dihapus dari `Kategori.java`,
kemudian method baca ditulis ulang dengan JDBC. Atribut, constructor, getter, setter,
`equals()`, `hashCode()`, dan `toString()` dibiarkan agar `JComboBox` di `FrmBuku` tetap bekerja.

## 6.1 `fromRow()`: satu baris menjadi satu object

```java
// Mengubah satu baris hasil query menjadi satu objek Kategori.
private static Kategori fromRow(ResultSet rs) throws SQLException {
    Kategori k = new Kategori(rs.getString("nama"), rs.getString("keterangan"));
    k.idkategori = rs.getInt("idkategori");
    return k;
}
```

## 6.2 Method baca

```java
public Kategori getById(int id) {
    String sql = "SELECT idkategori, nama, keterangan FROM kategori WHERE idkategori = ?";
    try (Connection con = DBHelper.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return fromRow(rs);
            }
        }
    } catch (SQLException e) {
        throw new RuntimeException("Gagal membaca kategori", e);
    }
    return new Kategori();
}

public ArrayList<Kategori> getAll() {
    return query("SELECT idkategori, nama, keterangan FROM kategori ORDER BY idkategori");
}

public ArrayList<Kategori> search(String keyword) {
    String sql = "SELECT idkategori, nama, keterangan FROM kategori "
            + "WHERE nama LIKE ? OR keterangan LIKE ? ORDER BY idkategori";
    String like = "%" + keyword + "%";
    return query(sql, like, like);
}

// Menjalankan SELECT dengan parameter teks (bila ada) untuk tanda tanya (?) pada query.
private ArrayList<Kategori> query(String sql, String... params) {
    ArrayList<Kategori> list = new ArrayList<>();
    try (Connection con = DBHelper.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
        for (int i = 0; i < params.length; i++) {
            ps.setString(i + 1, params[i]);
        }
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(fromRow(rs));
            }
        }
    } catch (SQLException e) {
        throw new RuntimeException("Gagal membaca kategori", e);
    }
    return list;
}
```

Pembahasan:

- `getById()` mengembalikan `new Kategori()` (id 0) bila id tidak ditemukan. Perilaku ini sama
  dengan backend memori, sehingga form yang sudah ada tidak terpengaruh.
- `getAll()` dan `search()` memakai `query()` yang sama. Perbedaannya hanya SQL dan parameter
  (`String...` berarti nol atau lebih `String`). Nilai `%` pada `LIKE` berarti "karakter apa
  saja", sehingga `%novel%` cocok dengan teks yang memuat `novel`.
- `ORDER BY idkategori` menjaga urutan baris, sebab tabel SQL tidak menjamin urutan tanpa
  `ORDER BY`.
- Tanda tangan method tidak berubah. Inilah abstraction: pemanggil hanya tahu *apa* yang
  dilakukan method, bukan *bagaimana* datanya diambil.

## 6.3 Hasil

`TestBackend` dari Pertemuan 12 dijalankan **tanpa satu baris pun diubah**:

```java
package frontend;

import backend.*;

public class TestBackend {
    public static void main(String[] args) {
        for (Kategori k : new Kategori().getAll()) {
            System.out.println(k.getIdkategori() + " " + k.getNama());
        }
        Buku b = new Buku().getById(1);
        System.out.println(b.getJudul() + " - " + b.getKategori().getNama());
    }
}
```

Output (disalin ke `out/testbackend.txt`):

```text
1 Novel
2 Referensi
3 Komik
Timun Mas - Novel
```

Outputnya sama dengan Pertemuan 12, tetapi datanya kini berasal dari MySQL. `FrmKategori` juga
dijalankan tanpa perubahan dan menampilkan tiga kategori dari database:

![FrmKategori membaca tiga kategori dari MySQL](img/frmkategori.png)

✅ Checkpoint Langkah 3 tercapai: `TestBackend` menghasilkan empat baris yang sama, dan
`FrmKategori` menampilkan tiga kategori dari MySQL. Perubahan data lewat SQL langsung akan
muncul saat form dijalankan ulang, karena form selalu memanggil `getAll()`.

---

# 7. Langkah 4 — Menulis Data (`save` dan `delete`)

## 7.1 `save()`

```java
public void save() {
    try (Connection con = DBHelper.getConnection()) {
        if (idkategori == 0) {
            String sql = "INSERT INTO kategori (nama, keterangan) VALUES (?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql,
                    Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, nama);
                ps.setString(2, keterangan);
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        idkategori = keys.getInt(1);
                    }
                }
            }
        } else {
            String sql = "UPDATE kategori SET nama = ?, keterangan = ? WHERE idkategori = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, nama);
                ps.setString(2, keterangan);
                ps.setInt(3, idkategori);
                ps.executeUpdate();
            }
        }
    } catch (SQLException e) {
        throw new RuntimeException("Gagal menyimpan kategori", e);
    }
}
```

## 7.2 `delete()`

```java
public void delete() {
    String sql = "DELETE FROM kategori WHERE idkategori = ?";
    try (Connection con = DBHelper.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idkategori);
        ps.executeUpdate();
    } catch (SQLException e) {
        throw new RuntimeException("Gagal menghapus kategori", e);
    }
}
```

Pembahasan:

- Aturan id tetap sama: id `0` berarti **tambah** (INSERT), selain itu berarti **ubah**
  (UPDATE). Pada INSERT, `idkategori` tidak dimasukkan karena diisi MySQL.
- `idkategori = keys.getInt(1)` mengisi id baru ke object. Form lalu menampilkan id itu di
  `txtIdKategori`, sehingga Simpan berikutnya menjadi UPDATE, bukan INSERT kedua.
- `nama` dan `keterangan` selalu dikirim lewat `?`. Karena itu kategori **`Sci-fi's`** (dengan
  tanda petik) tersimpan apa adanya, tanpa error sintaks SQL.
- `SQLException` ditangkap dan dilempar ulang sebagai `RuntimeException("Gagal menyimpan
  kategori", e)`. Tanda tangan `save()` tetap `void save()` tanpa `throws`, sehingga
  `FrmKategori` lama tetap dapat dikompilasi.

## 7.3 Hasil

`FrmKategori` dijalankan, lalu dua kategori ditambahkan lewat form: **Majalah** dan
**Sci-fi's**. Aplikasi ditutup dan dibuka kembali; keduanya masih ada karena tersimpan di MySQL:

![Kategori Majalah dan Sci-fi's tetap ada setelah aplikasi dibuka ulang](img/frmkategori-tambah.png)

Isi tabel `kategori` sesudah pengujian:

```text
idkategori  nama       keterangan
1           Novel      Koleksi buku novel
2           Referensi  Buku referensi ilmiah
3           Komik      Komik anak-anak
4           Majalah    Majalah mingguan
5           Sci-fi's   Koleksi fiksi ilmiah
```

✅ Checkpoint Langkah 4 tercapai: setelah aplikasi ditutup dan dijalankan lagi, Majalah masih
ada — perbedaan nyata dengan Pertemuan 12 yang datanya hilang saat program ditutup. Kategori
`Sci-fi's` tersimpan tanpa error. Setelah pengujian, data dikembalikan ke kondisi awal dengan
mengimpor ulang `dbperpus.sql`.

---

# 8. Langkah 5 — Menangani Error Database di GUI

## 8.1 Gejala awal

`FrmKategori` dijalankan, baris **Novel** dipilih, Hapus diklik, lalu Yes. Form tampak tidak
bereaksi. Jendela Output menampilkan `RuntimeException: Gagal menghapus kategori` dengan
`Caused by` yang menyebut `foreign key constraint fails`. Kategori Novel dipakai oleh buku
Timun Mas dan Bintang Terang, sehingga MySQL menolak penghapusannya. Exception yang tidak
ditangkap pada event handler hanya tercetak di Output; pengguna tidak melihat apa pun.

## 8.2 Perbaikan pada `FrmKategori`

Hanya bagian akhir `btnHapusActionPerformed` yang diubah:

```java
private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
    int row = tblKategori.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu.");
        return;
    }
    int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?",
            "Konfirmasi", JOptionPane.YES_NO_OPTION);
    if (jawab != JOptionPane.YES_OPTION) {
        return;
    }

    int id = (int) tblKategori.getValueAt(row, 0);
    try {
        new Kategori().getById(id).delete();
    } catch (RuntimeException ex) {
        JOptionPane.showMessageDialog(this,
                "Kategori tidak dapat dihapus karena masih dipakai oleh data buku.");
        return;
    }
    kosongkanForm();
    tampilkanData();
}
```

## 8.3 Hasil

Menghapus Novel sekarang menampilkan dialog yang dapat dimengerti pengguna, dan baris Novel
tetap ada:

![Dialog foreign key saat menghapus kategori Novel](img/frmkategori-error.png)

Menghapus Komik berhasil karena tidak ada buku yang memakainya (barisnya hilang dari tabel).

Pembahasan:

- `catch (RuntimeException ex)` menangkap exception yang dilempar backend. Karena `return`
  dijalankan di dalam `catch`, `kosongkanForm()` dan `tampilkanData()` tidak ikut berjalan,
  sehingga tabel tetap utuh.
- Pesan dialog ditulis untuk pengguna (bahasa sehari-hari), sedangkan detail teknis tetap
  tersedia lewat `ex.getCause()` bila perlu dicatat.
- `RuntimeException` adalah subclass `Exception`. `catch (RuntimeException ex)` menangkap
  `RuntimeException` dan semua turunannya (inheritance), tetapi tidak menangkap exception lain.

✅ Checkpoint Langkah 5 tercapai: hapus Novel menampilkan
"Kategori tidak dapat dihapus karena masih dipakai oleh data buku." dan baris Novel tetap ada;
hapus Komik berhasil. Setelah pengujian, data dikembalikan dengan mengimpor ulang `dbperpus.sql`.

---

# 9. Tugas Mandiri — Buku ke Database

## 9.1 Kerangka SQL JOIN dan `fromRow()`

`Buku.java` memakai kerangka yang disediakan jobsheet:

```java
private static final String SELECT = "SELECT b.idbuku, b.judul, b.penerbit, b.penulis, "
        + "k.idkategori, k.nama, k.keterangan "
        + "FROM buku b JOIN kategori k ON b.idkategori = k.idkategori ";

// Mengubah satu baris hasil JOIN menjadi objek Buku beserta objek Kategori-nya.
private static Buku fromRow(ResultSet rs) throws SQLException {
    Kategori k = new Kategori(rs.getString("nama"), rs.getString("keterangan"));
    k.setIdkategori(rs.getInt("idkategori"));
    Buku b = new Buku(k, rs.getString("judul"), rs.getString("penerbit"), rs.getString("penulis"));
    b.idbuku = rs.getInt("idbuku");
    return b;
}
```

Satu baris JOIN sudah memuat data buku sekaligus data kategorinya, sehingga object `Kategori`
bisa langsung dibentuk tanpa query tambahan (menghindari N+1 query).

## 9.2 Method baca

```java
public Buku getById(int id) {
    String sql = SELECT + "WHERE b.idbuku = ?";
    try (Connection con = DBHelper.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return fromRow(rs);
            }
        }
    } catch (SQLException e) {
        throw new RuntimeException("Gagal membaca buku", e);
    }
    return new Buku();
}

public ArrayList<Buku> getAll() {
    return query(SELECT + "ORDER BY b.idbuku");
}

public ArrayList<Buku> search(String keyword) {
    String sql = SELECT + "WHERE b.judul LIKE ? OR b.penerbit LIKE ? OR b.penulis LIKE ? "
            + "ORDER BY b.idbuku";
    String like = "%" + keyword + "%";
    return query(sql, like, like, like);
}
```

`query()` sama polanya dengan `Kategori.query()`; bedanya hasil baris diubah lewat
`Buku.fromRow()`. `getById()` mengembalikan `new Buku()` (id 0) bila id tidak ditemukan,
sehingga perilakunya sama seperti backend memori.

## 9.3 `save()` dan `delete()`

```java
public void save() {
    try (Connection con = DBHelper.getConnection()) {
        if (idbuku == 0) {
            String sql = "INSERT INTO buku (idkategori, judul, penerbit, penulis) "
                    + "VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql,
                    Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, kategori.getIdkategori());
                ps.setString(2, judul);
                ps.setString(3, penerbit);
                ps.setString(4, penulis);
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        idbuku = keys.getInt(1);
                    }
                }
            }
        } else {
            String sql = "UPDATE buku SET idkategori = ?, judul = ?, penerbit = ?, "
                    + "penulis = ? WHERE idbuku = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, kategori.getIdkategori());
                ps.setString(2, judul);
                ps.setString(3, penerbit);
                ps.setString(4, penulis);
                ps.setInt(5, idbuku);
                ps.executeUpdate();
            }
        }
    } catch (SQLException e) {
        throw new RuntimeException("Gagal menyimpan buku", e);
    }
}

public void delete() {
    String sql = "DELETE FROM buku WHERE idbuku = ?";
    try (Connection con = DBHelper.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idbuku);
        ps.executeUpdate();
    } catch (SQLException e) {
        throw new RuntimeException("Gagal menghapus buku", e);
    }
}
```

Pada INSERT dan UPDATE, kolom `idkategori` diisi dari `kategori.getIdkategori()`. Jika kategori
sebuah buku diubah lewat combo box di form, `UPDATE` ikut mengubah foreign key-nya, sehingga
hasil JOIN pada pembacaan berikutnya menampilkan kategori baru. Data memori (`DATA`, `nextId`,
blok `static`, `copy()`) dihapus, dan import JDBC ditambahkan. API publik (`getById`, `getAll`,
`search`, `save`, `delete`) tidak berubah, sehingga `FrmBuku` dan `TestBackend` tetap dapat
dikompilasi tanpa diubah.

## 9.4 Hasil

`TestBackend` menghasilkan output yang sama seperti Pertemuan 12:

```text
1 Novel
2 Referensi
3 Komik
Timun Mas - Novel
```

`FrmBuku` dibuka tanpa perubahan kode dan menampilkan tiga buku beserta nama kategorinya dari
hasil JOIN:

![FrmBuku membaca buku dan kategori dari MySQL](img/frmbuku.png)

Klik baris pertama mengisi form dengan data buku tersebut, termasuk combo kategori:

![Klik baris tabel mengisi form FrmBuku](img/frmbuku-terisi.png)

Buku baru **Laskar Pelangi** ditambahkan lewat form. Aplikasi ditutup lalu dibuka kembali, dan
buku itu masih ada (id 4 dari `AUTO_INCREMENT` MySQL):

![Buku baru tetap ada setelah aplikasi dibuka ulang](img/frmbuku-tetap.png)

Kategori buku tersebut diubah menjadi **Referensi** lewat combo box, lalu Simpan. Kolom Kategori
di tabel ikut berubah, dan perubahan itu juga tersimpan di database:

![Kategori buku berubah menjadi Referensi](img/frmbuku-ubah.png)

Baris di database setelah perubahan:

```text
1 | Timun Mas        | Novel
2 | Aljabar Linier   | Referensi
3 | Bintang Terang   | Novel
4 | Laskar Pelangi   | Referensi
```

Buku hasil pengujian kemudian dihapus lewat `delete()` sehingga data kembali seperti semula.
Penghapusan buku tidak terkena foreign key karena `buku` adalah tabel anak, bukan tabel induk.

✅ Checkpoint tugas tercapai: `Buku` memakai JOIN, `TestBackend` menghasilkan output yang sama,
`FrmBuku` bekerja tanpa diubah (tambah buku tetap ada setelah aplikasi dibuka ulang, ubah
kategori ikut mengubah kolom Kategori, dan hapus buku berhasil).

---

# 10. Jawaban Pertanyaan

### (a) Mengapa query ditulis dengan `?` pada `PreparedStatement`, dan apa yang terjadi pada `Sci-fi's` bila SQL dirakit dengan penyambungan teks?

Tanda `?` memisahkan nilai dari perintah SQL, sehingga driver mengirim nilai sebagai data dan
bukan sebagai potongan perintah. Jika SQL dirakit dengan penyambungan teks, `Sci-fi's` menjadi
`... VALUES ('Sci-fi's', ...)`; tanda petik di tengah memutus string SQL sehingga query gagal
dengan syntax error. Cara itu juga membuka celah SQL injection karena input pengguna ikut
ditafsirkan sebagai SQL.

### (b) FrmKategori hampir tidak berubah saat backend pindah dari memori ke database. Konsep OOP apa yang memungkinkan hal ini, dan di bagian kode mana kontraknya ditulis?

Konsepnya adalah **abstraction** (dibantu encapsulation): form hanya mengenal tanda tangan method
backend, tidak tahu apakah datanya berasal dari `ArrayList` atau MySQL. Kontraknya ditulis pada
deklarasi method publik backend, yaitu `getById(int)`, `getAll()`, `search(String)`, `save()`,
dan `delete()` di `Kategori.java` (dan `Buku.java`), yang nama, parameter, serta tipe
kembaliannya tidak berubah dari Pertemuan 12. Selama kontrak itu dipenuhi, isi method dapat
diganti tanpa menyentuh form.

### (c) `DBHelper.getConnection()` membuka koneksi baru untuk setiap operasi. Sebutkan satu kelebihan dan satu kekurangan pendekatan ini.

Kelebihannya sederhana dan aman: tidak ada koneksi yang perlu dikelola bersama, dan
try-with-resources menutup setiap koneksi secara otomatis sehingga kecil kemungkinan bocor.
Kekurangannya, membuka koneksi baru untuk setiap operasi menambah waktu (overhead) dan membebani
server, sehingga aplikasi dengan banyak pengguna bisa cepat kehabisan koneksi; solusinya adalah
connection pool, yang tidak dibahas pada jobsheet ini.

---

# 11. Konsep OOP pada Jobsheet Ini

| Konsep OOP | Contoh pada pengerjaan ini | Lokasi |
|---|---|---|
| Class, object, composition | `Kategori`/`Buku` dipetakan ke tabel; object ke baris; `Buku` punya `Kategori` menjadi foreign key | Langkah 1, 9 |
| Interface dan factory | `Connection`, `PreparedStatement`, `ResultSet`; `DriverManager.getConnection()` | Langkah 2 |
| Interface `AutoCloseable` | `try (Connection con = ...)` menutup resource otomatis | Langkah 2 |
| Encapsulation | URL, pengguna, dan kata sandi hanya di `DBHelper`; field backend `private` + getter/setter | Langkah 2 |
| Abstraction | `getAll()` bertanda tangan sama; form tidak tahu sumber data | Langkah 3, 9 |
| Exception | `SQLException` dibungkus `RuntimeException`; try-catch di form | Langkah 4, 5 |
| Inheritance (hierarki exception) | `catch (RuntimeException ex)` | Langkah 5 |
| Polymorphism | `Connection` diisi object driver MySQL; `Object` hasil `getValueAt` di-cast | Langkah 2, 5 |
| Overriding | `Kategori.toString()` dan `equals()` tetap dipakai `JComboBox` | Langkah 3, 9 |

---

# 12. Kesimpulan

1. Database `dbperpus` berhasil dibuat dari `dbperpus.sql`; primary key `AUTO_INCREMENT` dan
   foreign key `buku.idkategori` bekerja, termasuk menolak penghapusan kategori yang masih
   dipakai buku.
2. JDBC berhasil menghubungkan Java ke MySQL lewat `DBHelper`. `Connection`,
   `PreparedStatement`, dan `ResultSet` dipakai sebagai interface, dan try-with-resources
   memastikan koneksi selalu ditutup.
3. `Kategori` dan `Buku` kini membaca serta menulis ke MySQL tanpa mengubah tanda tangan method
   publiknya. Karena itu `FrmKategori`, `FrmBuku`, dan `TestBackend` dari Pertemuan 12 tetap
   berjalan tanpa perubahan kode.
4. `PreparedStatement` dengan `?` membuat nilai seperti `Sci-fi's` tersimpan dengan benar dan
   menghindari SQL injection; `RETURN_GENERATED_KEYS` membuat object langsung mengetahui id
   barunya sehingga Simpan berikutnya menjadi UPDATE.
5. `SQLException` yang dibungkus `RuntimeException` dan ditangkap di event handler membuat
   kegagalan foreign key tampil sebagai dialog yang jelas, bukan hanya pesan di jendela Output.
6. Tugas mandiri berhasil: `Buku` memakai JOIN untuk membentuk object `Kategori` dari baris
   buku, sehingga data buku dan kategorinya konsisten dan tetap tersimpan setelah aplikasi
   ditutup.
