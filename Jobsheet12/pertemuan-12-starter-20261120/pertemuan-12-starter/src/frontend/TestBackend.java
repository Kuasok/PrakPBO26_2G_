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
