package SistemCargoBandara.src;

import java.util.*;

public class Greedy {
    // Pilih kargo dengan rasio biaya/berat terbesar sampai kapasitas penuh
    static void greedy(List<Kargo> daftar, String tujuan, double kapasitas) {
        List<Kargo> kandidat = LinearSearch.cariTujuan(daftar, tujuan);
        if (kandidat.isEmpty()) {
            System.out.println("Tidak ada kargo ke tujuan tersebut.");
            return;
        }
        MergeSort.mergeSort(kandidat, (x, y) -> Double.compare(y.biaya / y.berat, x.biaya / x.berat));
        double totalBerat = 0;
        int totalBiaya = 0;
        for (Kargo k : kandidat) {
            boolean muat = totalBerat + k.berat <= kapasitas;
            System.out.printf("%s rasio %.2f -> %s%n", k, k.biaya / k.berat, muat ? "DIMUAT" : "DITUNDA");
            if (muat) {
                totalBerat += k.berat;
                totalBiaya += k.biaya;
            }
        }
        System.out.printf("Total berat: %.1f/%.1f kg | Pendapatan: Rp%d ribu%n", totalBerat, kapasitas, totalBiaya);
    }
}
