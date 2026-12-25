package SistemCargoBandara.src;

import java.util.*;

public class BinarySearch {
    // Binary Search berdasarkan ID (data harus sudah terurut)
    static Kargo binarySearch(List<Kargo> a, int id) {
        int low = 0, high = a.size() - 1, langkah = 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            System.out.println("Langkah " + langkah++ + ": cek ID " + a.get(mid).id);
            if (a.get(mid).id == id) return a.get(mid);
            if (a.get(mid).id < id) low = mid + 1;
            else high = mid - 1;
        }
        return null;
    }
}
