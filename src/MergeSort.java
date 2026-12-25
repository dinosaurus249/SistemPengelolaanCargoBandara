package SistemCargoBandara.src;

import java.util.*;

public class MergeSort {
    // Merge Sort: O(n log n)
    static void mergeSort(List<Kargo> a, Comparator<Kargo> c) {
        if (a.size() < 2) return;
        int mid = a.size() / 2;
        List<Kargo> kiri = new ArrayList<>(a.subList(0, mid));
        List<Kargo> kanan = new ArrayList<>(a.subList(mid, a.size()));
        mergeSort(kiri, c);
        mergeSort(kanan, c);
        int i = 0, j = 0, k = 0;
        while (i < kiri.size() && j < kanan.size())
            a.set(k++, c.compare(kiri.get(i), kanan.get(j)) <= 0 ? kiri.get(i++) : kanan.get(j++));
        while (i < kiri.size()) a.set(k++, kiri.get(i++));
        while (j < kanan.size()) a.set(k++, kanan.get(j++));
    }
}
