package frontend;

import backend.*;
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

    @SuppressWarnings("unchecked")
    public void tampilkanCmbKategori() {
        cmbKategori.setModel(new DefaultComboBoxModel(new Kategori().getAll().toArray()));
    }

    public void kosongkanForm() {
        txtIdBuku.setText("0");
        cmbKategori.setSelectedIndex(0);
        txtJudul.setText("");
        txtPenerbit.setText("");
        txtPenulis.setText("");
        txtJudul.requestFocus();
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

        Buku buku = new Buku();
        buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
        buku.setKategori((Kategori) cmbKategori.getSelectedItem());
        buku.setJudul(judul);
        buku.setPenulis(txtPenulis.getText());
        buku.setPenerbit(txtPenerbit.getText());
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
        Buku buku = new Buku().getById(id);

        txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
        cmbKategori.setSelectedItem(buku.getKategori());
        txtJudul.setText(buku.getJudul());
        txtPenerbit.setText(buku.getPenerbit());
        txtPenulis.setText(buku.getPenulis());
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanForm();
        tblBuku.clearSelection();
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        tampilkan(new Buku().search(txtCari.getText()));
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

    @SuppressWarnings("unchecked")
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
        btnHapus = new javax.swing.JButton();
        btnTambahBaru = new javax.swing.JButton();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBuku = new javax.swing.JTable();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        jLabel1.setText("ID Buku");
        jLabel2.setText("Kategori");
        jLabel3.setText("Judul");
        jLabel4.setText("Penerbit");
        jLabel5.setText("Penulis");
        txtIdBuku.setEnabled(false);
        cmbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(evt -> btnSimpanActionPerformed(evt));
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(evt -> btnHapusActionPerformed(evt));
        btnTambahBaru.setText("Tambah Baru");
        btnTambahBaru.addActionListener(evt -> btnTambahBaruActionPerformed(evt));
        btnCari.setText("Cari");
        btnCari.addActionListener(evt -> btnCariActionPerformed(evt));
        tblBuku.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {{null, null, null, null},{null, null, null, null},{null, null, null, null},{null, null, null, null}},
            new String [] {"Title 1", "Title 2", "Title 3", "Title 4"}));
        tblBuku.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBukuMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblBuku);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        javax.swing.GroupLayout.Alignment L = javax.swing.GroupLayout.Alignment.LEADING;
        javax.swing.GroupLayout.Alignment B = javax.swing.GroupLayout.Alignment.BASELINE;
        int P = javax.swing.GroupLayout.PREFERRED_SIZE, D = javax.swing.GroupLayout.DEFAULT_SIZE;
        layout.setHorizontalGroup(layout.createSequentialGroup().addContainerGap()
            .addGroup(layout.createParallelGroup(L)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(L).addComponent(jLabel1).addComponent(jLabel2).addComponent(jLabel3).addComponent(jLabel4).addComponent(jLabel5))
                    .addGap(18)
                    .addGroup(layout.createParallelGroup(L)
                        .addComponent(txtIdBuku, P, 70, P)
                        .addComponent(cmbKategori, P, 180, P)
                        .addComponent(txtJudul, D, 340, Short.MAX_VALUE)
                        .addComponent(txtPenerbit, P, 200, P)
                        .addComponent(txtPenulis, P, 200, P)))
                .addComponent(btnSimpan)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(btnTambahBaru).addGap(8).addComponent(btnHapus).addGap(18)
                    .addComponent(txtCari, D, 150, Short.MAX_VALUE).addGap(8).addComponent(btnCari))
                .addComponent(jScrollPane1, D, 520, Short.MAX_VALUE))
            .addContainerGap());
        layout.setVerticalGroup(layout.createSequentialGroup().addContainerGap()
            .addGroup(layout.createParallelGroup(B).addComponent(jLabel1).addComponent(txtIdBuku, P, D, P))
            .addGap(8)
            .addGroup(layout.createParallelGroup(B).addComponent(jLabel2).addComponent(cmbKategori, P, D, P))
            .addGap(8)
            .addGroup(layout.createParallelGroup(B).addComponent(jLabel3).addComponent(txtJudul, P, D, P))
            .addGap(8)
            .addGroup(layout.createParallelGroup(B).addComponent(jLabel4).addComponent(txtPenerbit, P, D, P))
            .addGap(8)
            .addGroup(layout.createParallelGroup(B).addComponent(jLabel5).addComponent(txtPenulis, P, D, P))
            .addGap(14).addComponent(btnSimpan).addGap(10)
            .addGroup(layout.createParallelGroup(B).addComponent(btnTambahBaru).addComponent(btnHapus).addComponent(txtCari, P, D, P).addComponent(btnCari))
            .addGap(10).addComponent(jScrollPane1, P, 150, P)
            .addContainerGap());
        pack();
    }

    private javax.swing.JButton btnCari, btnHapus, btnSimpan, btnTambahBaru;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblBuku;
    private javax.swing.JTextField txtCari, txtIdBuku, txtJudul, txtPenerbit, txtPenulis;

    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
        }
        java.awt.EventQueue.invokeLater(() -> new FrmBuku().setVisible(true));
    }
}
