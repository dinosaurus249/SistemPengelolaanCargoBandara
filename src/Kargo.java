package SistemCargoBandara.src;

import java.util.*;

public class Kargo {
    int id, biaya;          // biaya kirim dalam ribuan rupiah
    String barang, tujuan;
    double berat;           // kg

    Kargo(int id, String barang, String tujuan, double berat, int biaya) {
        this.id = id;
        this.barang = barang;
        this.tujuan = tujuan;
        this.berat = berat;
        this.biaya = biaya;
    }

    public String toString() {
        return String.format("| %-4d | %-20s | %-6s | %7.1f | %8d |", id, barang, tujuan, berat, biaya);
    }

    static void header() {
        System.out.println("| ID   | Barang               | Tujuan | Berat   | Biaya    |");
    }

    static void tampil(List<Kargo> a) {
        header();
        for (Kargo k : a) System.out.println(k);
        System.out.println("Jumlah: " + a.size() + " data");
    }
}
