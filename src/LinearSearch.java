package SistemCargoBandara.src;

import java.util.*;

public class LinearSearch {
    // Linear Search: cek data satu per satu, hasil bisa lebih dari satu
    static List<Kargo> cariTujuan(List<Kargo> daftar, String tujuan) {
        List<Kargo> hasil = new ArrayList<>();
        for (Kargo k : daftar)
            if (k.tujuan.equalsIgnoreCase(tujuan)) hasil.add(k);
        return hasil;
    }

    static List<Kargo> cariNama(List<Kargo> daftar, String nama) {
        List<Kargo> hasil = new ArrayList<>();
        for (Kargo k : daftar)
            if (k.barang.equalsIgnoreCase(nama)) hasil.add(k);
        return hasil;
    }
}
