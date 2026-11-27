-- Pertemuan 13: database perpustakaan mini (MySQL / MariaDB bawaan XAMPP)
CREATE DATABASE IF NOT EXISTS dbperpus CHARACTER SET utf8mb4;
USE dbperpus;

DROP TABLE IF EXISTS buku;
DROP TABLE IF EXISTS kategori;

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

INSERT INTO kategori (nama, keterangan) VALUES
    ('Novel', 'Koleksi buku novel'),
    ('Referensi', 'Buku referensi ilmiah'),
    ('Komik', 'Komik anak-anak');

INSERT INTO buku (idkategori, judul, penerbit, penulis) VALUES
    (1, 'Timun Mas', 'Elex Media', 'Bang Supit'),
    (2, 'Aljabar Linier', 'Springer', 'Alex Baldwin'),
    (1, 'Bintang Terang', 'Erlangga', 'Mat Sewoot');
