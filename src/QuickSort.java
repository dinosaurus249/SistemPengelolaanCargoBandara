package SistemCargoBandara.src;

import java.util.*;

public class QuickSort {
    // Quick Sort: rata-rata O(n log n), terburuk O(n^2)
    static void quickSort(List<Kargo> a, int low, int high, Comparator<Kargo> c) {
        if (low >= high) return;
        Kargo pivot = a.get(high);
        int i = low;
        for (int j = low; j < high; j++)
            if (c.compare(a.get(j), pivot) < 0) Collections.swap(a, i++, j);
        Collections.swap(a, i, high);
        quickSort(a, low, i - 1, c);
        quickSort(a, i + 1, high, c);
    }
}
