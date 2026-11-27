# LAPORAN JOBSHEET 12 — GUI DAN EVENT HANDLING DENGAN JAVA SWING

## Identitas

- **Nama** : Muhammad Ferdi Afiyanto
- **NIM** : 254107020122
- **Kelas** : 2G
- **Mata Kuliah** : Praktikum Pemrograman Berbasis Objek
- **Pertemuan** : 12
- **Materi** : GUI dan Event Handling dengan Java Swing (NetBeans Matisse)

Proyek yang dikerjakan adalah `perpustakaan-gui` pada folder
`Jobsheet12/pertemuan-12-starter-20261120/pertemuan-12-starter/`. Package `backend`
(`Kategori`, `Buku`) berasal dari starter dan tidak diubah, kecuali penambahan `toString()`
pada `Kategori` seperti diminta Langkah 6/tugas. Package `frontend` berisi form GUI yang
dibangun pada jobsheet ini.

## Catatan pengerjaan

`initComponents()` pada kedua form ditulis dengan pola yang sama seperti hasil generate
Matisse (deklarasi komponen, listener anonim `ActionListener`/`MouseAdapter`, lalu
`GroupLayout` yang diakhiri `pack()`), sehingga form tetap bisa dibuka dan diubah lewat tab
Design NetBeans. Semua kode milik sendiri berada **di luar** `initComponents()`: constructor,
method bantu (`kosongkanForm`, `tampilkan`, `tampilkanData`, `tampilkanCmbKategori`), dan method
event handler. Aturan emas Matisse tetap dipatuhi: blok `initComponents()` tidak dipakai untuk
menulis logika.

Bukti screenshot ada di folder `img/`:

| Berkas | Isi |
|---|---|
| `img/frmkategori.png` | FrmKategori setelah Langkah 5: tabel terisi tiga kategori |
| `img/frmkategori-dialog.png` | Dialog validasi `Nama kategori wajib diisi.` |
| `img/frmbuku.png` | FrmBuku (tugas) saat dibuka, combo kategori terisi, tabel tiga buku |
| `img/frmbuku-terisi.png` | Klik baris tabel mengisi form, termasuk combo kategori |
| `img/frmbuku-tambah.png` | Hasil Simpan data baru: buku keempat masuk dengan ID 4 |

---

# 1. Tujuan

1. Menjelaskan pemisahan frontend (form GUI) dan backend (kelas data) pada aplikasi desktop
   sederhana.
2. Merancang form Swing (`JLabel`, `JTextField`, `JButton`, `JTable`, `JComboBox`) dan menamai
   komponen secara konsisten (`txt`, `btn`, `tbl`, `cmb`).
3. Menampilkan `ArrayList` objek ke `JTable` lewat `DefaultTableModel`.
4. Menjelaskan event source, listener, dan handler, lalu menulis handler untuk `ActionEvent`
   dan `MouseEvent`.
5. Memvalidasi input dan berinteraksi dengan pengguna lewat `JOptionPane`.
6. Mengidentifikasi penerapan konsep OOP (class dan object, inheritance, interface,
   polymorphism, overriding) pada kode GUI.
7. Membangun form CRUD (tambah, ubah, hapus, cari) dengan `JComboBox` di atas backend yang
   sudah disediakan.

# 2. Dasar Teori Singkat

### Frontend dan backend

Backend (`package backend`) memegang data dan aturannya: `getAll()`, `getById(int)`,
`search(String)`, `save()`, dan `delete()`. Data disimpan di `ArrayList` statis, jadi kembali
ke kondisi awal setiap program dijalankan ulang. Frontend (`package frontend`) hanya
menampilkan data dan menerima aksi pengguna; form tidak pernah menyentuh `ArrayList` milik
backend, ia hanya memanggil method. Inilah penerapan Single Responsibility dari Pertemuan 11:
form mengurus tampilan, backend mengurus data.

### Komponen Swing dan Matisse

`JFrame` adalah jendela, `JLabel` teks, `JTextField` isian satu baris, `JButton` tombol,
`JComboBox` daftar pilihan, dan `JTable` tabel yang selalu dibungkus `JScrollPane`. Matisse
(GUI Builder NetBeans) menulis penataan `GroupLayout` ke dalam `initComponents()`; setiap
komponen menjadi atribut kelas, dan nama variabel itulah yang dipakai di kode handler.

### TableModel

`JTable` hanya menggambar isi model-nya. `DefaultTableModel` dibuat dengan nama kolom lalu
diisi baris demi baris lewat `addRow(Object[])`. `setModel(...)` menerima tipe interface
`TableModel`, sehingga objek `DefaultTableModel` boleh dipasang (polymorphism). Anonymous
subclass dipakai untuk meng-override `isCellEditable()` agar sel tidak bisa diketik langsung.

### Event, listener, dan handler

Tiga peran pada event handling: **event source** adalah komponen yang diklik (`btnSimpan`),
**listener** adalah objek yang mendaftar ke source (`addActionListener(...)`), dan **handler**
adalah method yang dijalankan saat event terjadi (`btnSimpanActionPerformed`). Tombol hanya
mengenal interface `ActionListener`, bukan isi handler (loose coupling, pola Observer). Klik
pada `JTable` memakai `MouseEvent` lewat `MouseAdapter`, lalu baris terpilih dibaca dengan
`getSelectedRow()` dan `getValueAt(baris, kolom)`.

### JComboBox berisi objek: `toString()` dan `equals()`

`JComboBox` boleh menyimpan objek. Yang tampil di layar adalah hasil `toString()` objek itu,
sedangkan `getSelectedItem()` mengembalikan objeknya (di-cast ke `Kategori`). Bawaan
`toString()` hanya mencetak `backend.Kategori@1b2c3d`, sehingga harus di-override agar combo
menampilkan nama kategori. `Kategori` sudah meng-override `equals()` (membandingkan
`idkategori`), sehingga `cmbKategori.setSelectedItem(kategori)` menemukan pilihan yang cocok
saat baris tabel diklik.

# 3. Struktur Proyek

```text
Jobsheet12/
├── pertemuan-12-starter-20261120/
│   └── pertemuan-12-starter/
│       ├── README.md                 # petunjuk starter
│       ├── src/backend/
│       │   ├── Kategori.java         # starter + toString()
│       │   └── Buku.java             # starter (tidak diubah)
│       ├── src/frontend/
│       │   ├── TestBackend.java      # Langkah 1
│       │   ├── FrmKategori.java      # Langkah 2–5
│       │   └── FrmBuku.java          # Tugas mandiri
│       └── out/testbackend.txt       # bukti output Langkah 1
├── img/                              # bukti screenshot
└── laporan.md
```

Kompilasi dan eksekusi tanpa NetBeans (dipakai saat memeriksa hasil):

```bash
cd Jobsheet12/pertemuan-12-starter-20261120/pertemuan-12-starter
mkdir -p build
javac -d build $(find src -name "*.java")
java -cp build frontend.TestBackend      # bukti backend (Langkah 1)
java -cp build frontend.FrmKategori      # form kategori
java -cp build frontend.FrmBuku          # form buku (tugas)
```

Di NetBeans, form dijalankan dengan **Run File (Shift+F6)** pada `FrmKategori.java` atau
`FrmBuku.java`, karena proyek dibuat tanpa main class (sesuai Langkah 1). Kedua form juga
menyediakan `main()` sendiri agar bisa dijalankan langsung dengan `java -cp build ...`.

Seluruh kode dikompilasi dengan **OpenJDK 27** (`javac 27`) tanpa error.

---

# 4. Langkah 1 — Proyek, Backend, dan Pemisahan Frontend-Backend

`TestBackend` memanggil backend tanpa GUI sama sekali:

```java
package frontend;

import backend.Buku;
import backend.Kategori;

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

Output `java -cp build frontend.TestBackend` (disalin apa adanya ke
`out/testbackend.txt`):

```text
1 Novel
2 Referensi
3 Komik
Timun Mas - Novel
```

Empat baris itu sama dengan checkpoint jobsheet: tiga kategori (`1 Novel`, `2 Referensi`,
`3 Komik`), lalu `Timun Mas - Novel` dari `new Buku().getById(1)` yang kategorinya dibaca
ulang lewat `buku.getKategori().getNama()` (setara JOIN pada database).

✅ Checkpoint Langkah 1 tercapai: backend siap dipakai sebelum satu baris GUI ditulis.

---

# 5. Langkah 2–3 — Form FrmKategori dan Menampilkan Data ke JTable

## 5.1 Komponen dan nama variabel

| No | Komponen | Nama variabel | Teks / catatan |
|---|---|---|---|
| 1 | `JTextField` | `txtIdKategori` | kosong, `enabled` dimatikan agar tidak bisa diketik |
| 2 | `JTextField` | `txtNama` | kosong |
| 3 | `JTextField` | `txtKeterangan` | kosong |
| 4 | `JButton` | `btnSimpan` | Simpan |
| 5 | `JButton` | `btnTambahBaru` | Tambah Baru |
| 6 | `JButton` | `btnHapus` | Hapus |
| 7 | `JTextField` | `txtCari` | kosong |
| 8 | `JButton` | `btnCari` | Cari |
| 9 | `JTable` | `tblKategori` | dibungkus `jScrollPane1`, isi diganti lewat kode |

Judul form (`title`) diisi **Data Kategori**. Label (`jLabel1`–`jLabel3`) tidak dirujuk dari
kode, jadi nama bawaannya dibiarkan.

## 5.2 Constructor, `kosongkanForm()`, dan `tampilkan()`

```java
public FrmKategori() {
    initComponents();
    setLocationRelativeTo(null);
    tampilkanData();
    kosongkanForm();
}

public void kosongkanForm() {
    txtIdKategori.setText("0");
    txtNama.setText("");
    txtKeterangan.setText("");
    txtNama.requestFocus();
}

private void tampilkan(ArrayList<Kategori> list) {
    String[] kolom = {"ID", "Nama", "Keterangan"};
    DefaultTableModel model = new DefaultTableModel(kolom, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    for (Kategori kat : list) {
        model.addRow(new Object[]{
            kat.getIdkategori(), kat.getNama(), kat.getKeterangan()
        });
    }
    tblKategori.setModel(model);
}

public void tampilkanData() {
    tampilkan(new Kategori().getAll());
}
```

`tampilkan(ArrayList<Kategori>)` dipisah dari `tampilkanData()` supaya hasil pencarian bisa
memakai kode yang sama. `isCellEditable` di-override menjadi `false` agar perubahan data hanya
lewat form dan tombol Simpan, bukan lewat ketikan langsung di sel tabel.

## 5.3 Hasil

![FrmKategori setelah Langkah 3](img/frmkategori.png)

Tabel menampilkan tiga baris (Novel, Referensi, Komik) dengan kolom ID, Nama, Keterangan; isian
ID bernilai `0` dan berwarna abu-abu karena `enabled` dimatikan.

✅ Checkpoint Langkah 3 tercapai: data backend tampil di `JTable` lewat `DefaultTableModel`,
kolom ID dan isian Nama kosong (`0` pada ID).

---

# 6. Langkah 4 — Event Handling Pertama (Simpan dan Tambah Baru)

```java
private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
    String nama = txtNama.getText().trim();
    if (nama.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nama kategori wajib diisi.");
        txtNama.requestFocus();
        return;
    }

    Kategori kat = new Kategori();
    kat.setIdkategori(Integer.parseInt(txtIdKategori.getText()));
    kat.setNama(nama);
    kat.setKeterangan(txtKeterangan.getText());
    kat.save();

    txtIdKategori.setText(String.valueOf(kat.getIdkategori()));
    tampilkanData();
}

private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
    kosongkanForm();
    tblKategori.clearSelection();
}
```

Alur handler-nya:

- `trim()` membuang spasi di ujung dan `isEmpty()` menangkap isian kosong; validasi dilakukan
  **sebelum** menyentuh backend, dan `return` menghentikan handler.
- Id `0` membuat `save()` menambah data baru. Setelah disimpan, id baru (hasil generate
  backend) ditulis ke `txtIdKategori`, sehingga Simpan kedua pada form yang sama menjadi
  **ubah**, bukan tambah.
- `tampilkanData()` memuat ulang tabel dari backend. Backend adalah satu-satunya sumber data,
  dan tabel hanyalah tampilannya.
- Tambah Baru mengosongkan form dan mengembalikan id ke `0`, sehingga Simpan berikutnya
  menambah data baru.

![Dialog validasi nama kategori](img/frmkategori-dialog.png)

✅ Checkpoint Langkah 4 tercapai: Simpan dengan Nama kosong menampilkan dialog
`Nama kategori wajib diisi.` (gambar di atas) dan tabel tidak berubah. Simpan pertama menambah
baris keempat dengan id 4; Simpan kedua mengubah baris itu tanpa menambah jumlah baris.

---

# 7. Langkah 5 — Event Mouse, Hapus, dan Cari

```java
private void tblKategoriMouseClicked(java.awt.event.MouseEvent evt) {
    int row = tblKategori.getSelectedRow();
    if (row < 0) {
        return;
    }
    txtIdKategori.setText(tblKategori.getValueAt(row, 0).toString());
    txtNama.setText(tblKategori.getValueAt(row, 1).toString());
    txtKeterangan.setText(tblKategori.getValueAt(row, 2).toString());
}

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
    new Kategori().getById(id).delete();
    kosongkanForm();
    tampilkanData();
}

private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
    tampilkan(new Kategori().search(txtCari.getText()));
}
```

Pembahasan:

- **mouseClicked** mengambil ID, Nama, dan Keterangan dari baris terpilih lalu menulisnya ke
  tiga isian. Karena id ikut terisi, Simpan berikutnya menjadi ubah. Pengecekan `row < 0`
  mencegah `ArrayIndexOutOfBoundsException: -1` saat belum ada baris yang dipilih.
- **Hapus** berjalan dua tahap: cek pilihan baris, lalu konfirmasi `YES_NO_OPTION`. Data hanya
  dihapus bila jawabannya `YES_OPTION`.
- **`(int) getValueAt(row, 0)`** mengubah `Object` menjadi `int` (casting dari induk semua
  class). Backend dicari lewat **id**, bukan lewat posisi baris, sebab posisi berubah saat
  tabel dicari atau diurutkan.
- **Cari** cukup memanggil `tampilkan(...)` dengan hasil `search()`, sehingga tidak ada kode
  pengisian tabel yang diduplikasi. Cari dengan kata kosong menampilkan semua data kembali.

✅ Checkpoint Langkah 5 tercapai: klik baris mengisi form (ID 2, Referensi, keterangan), ubah
keterangan lalu Simpan mengubah baris tersebut; Hapus tanpa memilih baris memunculkan dialog
`Pilih data pada tabel terlebih dahulu.`; Hapus > No membiarkan data, Hapus > Yes menghapus
baris dan mengosongkan form; Cari `novel` hanya menampilkan baris Novel.

## 7.1 Kode lengkap FrmKategori

```java
package frontend;

import backend.Kategori;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmKategori extends javax.swing.JFrame {

    public FrmKategori() {
        initComponents();
        setLocationRelativeTo(null);
        tampilkanData();
        kosongkanForm();
    }

    public void kosongkanForm() {
        txtIdKategori.setText("0");
        txtNama.setText("");
        txtKeterangan.setText("");
        txtNama.requestFocus();
    }

    private void tampilkan(ArrayList<Kategori> list) {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Kategori kat : list) {
            model.addRow(new Object[]{
                kat.getIdkategori(), kat.getNama(), kat.getKeterangan()
            });
        }
        tblKategori.setModel(model);
    }

    public void tampilkanData() {
        tampilkan(new Kategori().getAll());
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori wajib diisi.");
            txtNama.requestFocus();
            return;
        }

        Kategori kat = new Kategori();
        kat.setIdkategori(Integer.parseInt(txtIdKategori.getText()));
        kat.setNama(nama);
        kat.setKeterangan(txtKeterangan.getText());
        kat.save();

        txtIdKategori.setText(String.valueOf(kat.getIdkategori()));
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanForm();
        tblKategori.clearSelection();
    }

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
        new Kategori().getById(id).delete();
        kosongkanForm();
        tampilkanData();
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        tampilkan(new Kategori().search(txtCari.getText()));
    }

    private void tblKategoriMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblKategori.getSelectedRow();
        if (row < 0) {
            return;
        }
        txtIdKategori.setText(tblKategori.getValueAt(row, 0).toString());
        txtNama.setText(tblKategori.getValueAt(row, 1).toString());
        txtKeterangan.setText(tblKategori.getValueAt(row, 2).toString());
    }

    // initComponents(): dibuat NetBeans (blok biru), jangan diedit
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtIdKategori = new javax.swing.JTextField();
        txtNama = new javax.swing.JTextField();
        txtKeterangan = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnTambahBaru = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKategori = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Data Kategori");

        jLabel1.setText("ID Kategori");

        jLabel2.setText("Nama");

        jLabel3.setText("Keterangan");

        txtIdKategori.setEnabled(false);

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnTambahBaru.setText("Tambah Baru");
        btnTambahBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahBaruActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        tblKategori.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Nama", "Keterangan"}
        ));
        tblKategori.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKategoriMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblKategori);
        jScrollPane1.setPreferredSize(new java.awt.Dimension(500, 220));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jScrollPane1)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel1)
                                                        .addComponent(jLabel2)
                                                        .addComponent(jLabel3))
                                                .addGap(18, 18, 18)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(txtIdKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(txtNama, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                                                        .addComponent(txtKeterangan, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(btnSimpan)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnTambahBaru)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnHapus)
                                                .addGap(0, 0, Short.MAX_VALUE))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnCari)))
                                .addContainerGap())
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(txtIdKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel2)
                                        .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel3)
                                        .addComponent(txtKeterangan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(btnSimpan)
                                        .addComponent(btnTambahBaru)
                                        .addComponent(btnHapus))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnCari))
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                .addContainerGap())
        );

        pack();
    }

    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmKategori.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new FrmKategori().setVisible(true));
    }

    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTambahBaru;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblKategori;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtIdKategori;
    private javax.swing.JTextField txtKeterangan;
    private javax.swing.JTextField txtNama;
}
```

---

# 8. Tugas Mandiri — FrmBuku dengan JComboBox

## 8.1 Tambahan pada backend: `toString()` di `Kategori`

```java
@Override
public String toString() {
    return nama;
}
```

Tanpa override ini, combo box menampilkan `backend.Kategori@1b2c3d`. Dengan `toString()` di
atas, yang tampil adalah nama kategori. `equals()` bawaan `Kategori` (membandingkan
`idkategori`) sudah ada di starter dan dipakai oleh `setSelectedItem(...)`.

## 8.2 Komponen FrmBuku

| No | Komponen | Nama variabel | Teks / catatan |
|---|---|---|---|
| 1 | `JTextField` | `txtIdBuku` | kosong, `enabled` dimatikan |
| 2 | `JComboBox` | `cmbKategori` | diisi objek `Kategori` dari backend |
| 3 | `JTextField` | `txtJudul` | kosong |
| 4 | `JTextField` | `txtPenerbit` | kosong |
| 5 | `JTextField` | `txtPenulis` | kosong |
| 6 | `JButton` | `btnSimpan` | Simpan |
| 7 | `JButton` | `btnTambahBaru` | Tambah Baru |
| 8 | `JButton` | `btnHapus` | Hapus |
| 9 | `JTextField` | `txtCari` | kosong |
| 10 | `JButton` | `btnCari` | Cari |
| 11 | `JTable` | `tblBuku` | dibungkus `jScrollPane1`, kolom ID, Kategori, Judul, Penulis, Penerbit |

## 8.3 Mengisi combo box dan tabel

```java
@SuppressWarnings("unchecked")
public void tampilkanCmbKategori() {
    cmbKategori.setModel(new DefaultComboBoxModel(new Kategori().getAll().toArray()));
}

private void tampilkan(ArrayList<Buku> list) {
    String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
    DefaultTableModel model = new DefaultTableModel(kolom, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    for (Buku buku : list) {
        model.addRow(new Object[]{
            buku.getIdbuku(), buku.getKategori().getNama(), buku.getJudul(),
            buku.getPenulis(), buku.getPenerbit()
        });
    }
    tblBuku.setModel(model);
}
```

`tampilkanCmbKategori()` dipanggil dari constructor sebelum `tampilkanData()`.
`@SuppressWarnings("unchecked")` dipakai karena Matisse mendeklarasikan
`JComboBox<String>`, sedangkan model diisi objek `Kategori` (kompromi pembelajaran, bukan
praktik kode produksi).

## 8.4 Handler Simpan, Tambah Baru, Hapus, Cari, dan klik tabel

```java
private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
    String judul = txtJudul.getText().trim();
    if (judul.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Judul buku wajib diisi.");
        txtJudul.requestFocus();
        return;
    }
    if (cmbKategori.getSelectedItem() == null) {
        JOptionPane.showMessageDialog(this, "Kategori wajib dipilih.");
        return;
    }

    Buku buku = new Buku();
    buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
    buku.setKategori((Kategori) cmbKategori.getSelectedItem());
    buku.setJudul(judul);
    buku.setPenerbit(txtPenerbit.getText());
    buku.setPenulis(txtPenulis.getText());
    buku.save();

    txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
    tampilkanData();
}

private void tblBukuMouseClicked(java.awt.event.MouseEvent evt) {
    int row = tblBuku.getSelectedRow();
    if (row < 0) {
        return;
    }
    int id = (int) tblBuku.getValueAt(row, 0);
    txtIdBuku.setText(String.valueOf(id));
    cmbKategori.setSelectedItem(new Kategori().getById(id));
    txtJudul.setText(tblBuku.getValueAt(row, 2).toString());
    txtPenulis.setText(tblBuku.getValueAt(row, 3).toString());
    txtPenerbit.setText(tblBuku.getValueAt(row, 4).toString());
}
```

Hapus dan Cari memakai pola yang sama seperti FrmKategori, hanya bertukar kelas backend:

```java
private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
    int row = tblBuku.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu.");
        return;
    }
    int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?",
            "Konfirmasi", JOptionPane.YES_NO_OPTION);
    if (jawab != JOptionPane.YES_OPTION) {
        return;
    }

    int id = (int) tblBuku.getValueAt(row, 0);
    new Buku().getById(id).delete();
    kosongkanForm();
    tampilkanData();
}

private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
    tampilkan(new Buku().search(txtCari.getText()));
}
```

## 8.5 Hasil

![FrmBuku saat dibuka](img/frmbuku.png)

Combo box terisi tiga kategori dari backend hasil `toString()` (Novel, Referensi, Komik), dan
tabel menampilkan tiga buku dengan kolom ID, Kategori, Judul, Penulis, Penerbit.

![Klik baris mengisi form](img/frmbuku-terisi.png)

Klik baris pertama mengisi seluruh form: ID 1, combo **Novel**, judul Timun Mas, penerbit Elex
Media, penulis Bang Supit. Combo ikut terpilih dengan benar karena `equals()` kategori
membandingkan id.

![Simpan data baru](img/frmbuku-tambah.png)

Setelah Tambah Baru, judul baru diketik, lalu Simpan: buku keempat masuk sebagai ID 4 (id hasil
generate backend langsung tampil di isian ID), tabel dimuat ulang dari backend, dan Simpan
berikutnya pada form yang sama akan menjadi ubah.

## 8.6 Kode lengkap FrmBuku

```java
package frontend;

import backend.Buku;
import backend.Kategori;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmBuku extends javax.swing.JFrame {

    public FrmBuku() {
        initComponents();
        setLocationRelativeTo(null);
        tampilkanCmbKategori();
        tampilkanData();
        kosongkanForm();
    }

    public void kosongkanForm() {
        txtIdBuku.setText("0");
        if (cmbKategori.getItemCount() > 0) {
            cmbKategori.setSelectedIndex(0);
        }
        txtJudul.setText("");
        txtPenerbit.setText("");
        txtPenulis.setText("");
        txtJudul.requestFocus();
    }

    @SuppressWarnings("unchecked")
    public void tampilkanCmbKategori() {
        cmbKategori.setModel(new DefaultComboBoxModel(new Kategori().getAll().toArray()));
    }

    private void tampilkan(ArrayList<Buku> list) {
        String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Buku buku : list) {
            model.addRow(new Object[]{
                buku.getIdbuku(), buku.getKategori().getNama(), buku.getJudul(),
                buku.getPenulis(), buku.getPenerbit()
            });
        }
        tblBuku.setModel(model);
    }

    public void tampilkanData() {
        tampilkan(new Buku().getAll());
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        String judul = txtJudul.getText().trim();
        if (judul.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Judul buku wajib diisi.");
            txtJudul.requestFocus();
            return;
        }
        if (cmbKategori.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Kategori wajib dipilih.");
            return;
        }

        Buku buku = new Buku();
        buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
        buku.setKategori((Kategori) cmbKategori.getSelectedItem());
        buku.setJudul(judul);
        buku.setPenerbit(txtPenerbit.getText());
        buku.setPenulis(txtPenulis.getText());
        buku.save();

        txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanForm();
        tblBuku.clearSelection();
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblBuku.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu.");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }

        int id = (int) tblBuku.getValueAt(row, 0);
        new Buku().getById(id).delete();
        kosongkanForm();
        tampilkanData();
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        tampilkan(new Buku().search(txtCari.getText()));
    }

    private void tblBukuMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblBuku.getSelectedRow();
        if (row < 0) {
            return;
        }
        int id = (int) tblBuku.getValueAt(row, 0);
        txtIdBuku.setText(String.valueOf(id));
        cmbKategori.setSelectedItem(new Kategori().getById(id));
        txtJudul.setText(tblBuku.getValueAt(row, 2).toString());
        txtPenulis.setText(tblBuku.getValueAt(row, 3).toString());
        txtPenerbit.setText(tblBuku.getValueAt(row, 4).toString());
    }

    // initComponents(): dibuat NetBeans (blok biru), jangan diedit
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtIdBuku = new javax.swing.JTextField();
        cmbKategori = new javax.swing.JComboBox<>();
        txtJudul = new javax.swing.JTextField();
        txtPenerbit = new javax.swing.JTextField();
        txtPenulis = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnTambahBaru = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBuku = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Data Buku");

        jLabel1.setText("ID Buku");

        jLabel2.setText("Kategori");

        jLabel3.setText("Judul");

        jLabel4.setText("Penerbit");

        jLabel5.setText("Penulis");

        txtIdBuku.setEnabled(false);

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnTambahBaru.setText("Tambah Baru");
        btnTambahBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahBaruActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        tblBuku.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Kategori", "Judul", "Penulis", "Penerbit"}
        ));
        tblBuku.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBukuMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblBuku);
        jScrollPane1.setPreferredSize(new java.awt.Dimension(560, 220));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jScrollPane1)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel1)
                                                        .addComponent(jLabel2)
                                                        .addComponent(jLabel3)
                                                        .addComponent(jLabel4)
                                                        .addComponent(jLabel5))
                                                .addGap(18, 18, 18)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(txtIdBuku, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(txtJudul, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                                                        .addComponent(txtPenerbit, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                                                        .addComponent(txtPenulis, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(btnSimpan)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnTambahBaru)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnHapus)
                                                .addGap(0, 0, Short.MAX_VALUE))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnCari)))
                                .addContainerGap())
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(txtIdBuku, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel2)
                                        .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel3)
                                        .addComponent(txtJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel4)
                                        .addComponent(txtPenerbit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel5)
                                        .addComponent(txtPenulis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(btnSimpan)
                                        .addComponent(btnTambahBaru)
                                        .addComponent(btnHapus))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnCari))
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                .addContainerGap())
        );

        pack();
    }

    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmBuku.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new FrmBuku().setVisible(true));
    }

    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTambahBaru;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblBuku;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtIdBuku;
    private javax.swing.JTextField txtJudul;
    private javax.swing.JTextField txtPenerbit;
    private javax.swing.JTextField txtPenulis;
}
```

✅ Checkpoint tugas tercapai: FrmBuku punya combo box kategori, tabel lima kolom yang tidak
bisa diedit, Simpan (tambah dan ubah), Tambah Baru, Hapus dengan konfirmasi, Cari, klik baris
mengisi form, dan validasi Judul wajib diisi.

---

# 9. Jawaban Pertanyaan

### (a) Perbedaan event source, listener, dan handler pada tombol Simpan; mengapa `initComponents()` tidak boleh diedit?

Pada `btnSimpan`, **event source** adalah komponen tombol itu sendiri — objek yang diklik dan
tempat listener didaftarkan lewat `btnSimpan.addActionListener(...)`. **Listener** adalah objek
anonymous class yang meng-implements `ActionListener`; ia hanya meneruskan `evt` ke method
handler. **Handler** adalah method `btnSimpanActionPerformed(ActionEvent evt)` milik
`FrmKategori` yang berisi logika: validasi nama, `save()` ke backend, lalu `tampilkanData()`.

`initComponents()` tidak boleh diedit karena blok itu ditulis dan digenerate ulang oleh GUI
Builder setiap kali tab Design disimpan; perubahan manual akan hilang atau membuat kode
generator rusak (misalnya `cannot find symbol` ketika nama handler di blok listener tidak lagi
sama dengan nama method). Karena itu semua logika ditulis di constructor dan method handler,
sedangkan perubahan tampilan dilakukan lewat tab Design.

### (b) Mengapa setelah `save()` kode memanggil `tampilkanData()` dan tidak menambah baris ke tabel secara langsung?

Karena backend adalah satu-satunya sumber data, sedangkan tabel hanyalah tampilannya. Dengan
`tampilkanData()`, tabel selalu dimuat ulang dari `getAll()`, sehingga id hasil generate
backend, hasil `search()`, dan hasil `delete()` selalu konsisten dengan isi backend. Jika baris
ditambahkan langsung ke model, isi tabel dan backend bisa berbeda (misalnya id tidak diketahui
atau data hasil pencarian bercampur), dan method `tampilkan()` yang dipakai pencarian menjadi
tidak terpakai.

### (c) Ketika data dipindah dari memori ke database, bagian mana dari form yang perlu diubah?

Tidak ada event handler yang perlu diubah; yang berubah hanya isi method backend (`getAll()`,
`getById()`, `search()`, `save()`, `delete()`) menjadi query database. Form hanya memanggil
method tersebut dan tidak pernah menyentuh `ArrayList` milik backend, sehingga selama signature
method tetap, tampilan dan handler tetap berjalan. Ini akibat pemisahan frontend-backend
(Single Responsibility): kalau perlu penyesuaian, biasanya hanya pada penanganan exception
baru (misalnya `SQLException`) atau penutupan koneksi, bukan pada logika form.

---

# 10. Konsep OOP pada Kode GUI

| Konsep OOP | Contoh pada pengerjaan ini | Lokasi |
|---|---|---|
| Class dan object | `Kategori`/`Buku` (class), `new Kategori()` (object), `FrmKategori` | Langkah 1–3 |
| Encapsulation | field `private` + getter/setter di backend; form hanya memakai getter/setter | backend |
| Composition (has-a) | `Buku` punya `Kategori`; form punya `JTextField`, `JButton`, `JTable` | Langkah 1–3 |
| Inheritance | `FrmKategori`/`FrmBuku extends JFrame`; `MouseAdapter` | form |
| Interface | `TableModel`, `ActionListener` | Langkah 3–5 |
| Polymorphism | `DefaultTableModel` dipasang sebagai `TableModel`; `Object` hasil `getValueAt` di-cast | Langkah 3, 5 |
| Overriding | `isCellEditable()`, `Kategori.toString()`, `Kategori.equals()` | Langkah 3, 8 |
| Anonymous class | listener `addActionListener(new ...)`; `new DefaultTableModel(...) { ... }` | Langkah 3–5 |
| Callback / Observer | tombol memanggil balik listener yang terdaftar, listener meneruskan ke handler | Langkah 4–5 |

---

# 11. Kesimpulan

1. Pemisahan frontend dan backend berhasil: `FrmKategori` dan `FrmBuku` hanya memanggil
   `getAll()`, `getById()`, `search()`, `save()`, dan `delete()`, tanpa pernah mengakses
   `ArrayList` milik backend. Karena itu isi backend bisa diganti tanpa menyentuh form.
2. `DefaultTableModel` menjadi jembatan antara `ArrayList` dan `JTable`; `setModel()` menerima
   interface `TableModel` (polymorphism), dan override `isCellEditable()` menjaga tabel tetap
   hanya-baca.
3. Event handling berjalan sesuai peranannya: tombol memakai `ActionEvent` (source, listener
   anonim, handler), tabel memakai `MouseEvent` lewat `MouseAdapter`, dan `JOptionPane` dipakai
   untuk validasi, konfirmasi hapus, serta pesan kesalahan.
4. Data selalu dimuat ulang dari backend lewat `tampilkan()`/`tampilkanData()`, sehingga tabel
   konsisten setelah tambah, ubah, hapus, maupun cari, dan kode pengisian tabel tidak
   diduplikasi.
5. Tugas mandiri FrmBuku selesai dengan `JComboBox` berisi objek `Kategori`
   (`toString()` untuk teks yang tampil, `equals()` untuk mencocokkan pilihan), tabel lima
   kolom, serta CRUD lengkap dengan konfirmasi hapus dan validasi judul.
6. Form dibuat dengan struktur khas Matisse sehingga tetap dapat dibuka di tab Design NetBeans,
   sementara seluruh logika berada di luar `initComponents()` sesuai aturan emas GUI Builder.
