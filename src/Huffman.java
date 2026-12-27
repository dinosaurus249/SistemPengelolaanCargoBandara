package SistemCargoBandara.src;

import java.util.*;

public class Huffman {
    static class HNode {
        char huruf;
        int frek;
        HNode left, right;
        HNode(char huruf, int frek) { this.huruf = huruf; this.frek = frek; }
        HNode(HNode l, HNode r) { left = l; right = r; frek = l.frek + r.frek; }
        boolean daun() { return left == null; }
    }

    static void buatKode(HNode n, String kode, Map<Character, String> peta) {
        if (n.daun()) {
            peta.put(n.huruf, kode.isEmpty() ? "0" : kode);
            return;
        }
        buatKode(n.left, kode + "0", peta);
        buatKode(n.right, kode + "1", peta);
    }

    static void huffman(String teks) {
        Map<Character, Integer> frek = new TreeMap<>();
        for (char c : teks.toCharArray()) frek.put(c, frek.getOrDefault(c, 0) + 1);

        PriorityQueue<HNode> antrean = new PriorityQueue<>((a, b) -> a.frek - b.frek);
        for (char c : frek.keySet()) antrean.add(new HNode(c, frek.get(c)));
        System.out.println("\nProses pembentukan pohon:");
        while (antrean.size() > 1) {
            HNode a = antrean.poll(), b = antrean.poll();
            HNode induk = new HNode(a, b);
            System.out.println("Gabung " + label(a) + " + " + label(b) + " = " + induk.frek);
            antrean.add(induk);
        }
        HNode akar = antrean.poll();
        Map<Character, String> peta = new TreeMap<>();
        buatKode(akar, "", peta);

        System.out.println("\nKarakter | Frekuensi | Kode");
        for (char c : peta.keySet())
            System.out.printf("'%c'      | %9d | %s%n", c, frek.get(c), peta.get(c));

        StringBuilder encoded = new StringBuilder();
        for (char c : teks.toCharArray()) encoded.append(peta.get(c));

        StringBuilder decoded = new StringBuilder();
        HNode n = akar;
        for (char bit : encoded.toString().toCharArray()) {
            if (!n.daun()) n = bit == '0' ? n.left : n.right;
            if (n.daun()) {
                decoded.append(n.huruf);
                n = akar;
            }
        }
        System.out.println("\nTeks asli : " + teks);
        System.out.println("Encoded   : " + encoded);
        System.out.println("Decoded   : " + decoded);
        System.out.printf("Ukuran    : %d bit -> %d bit (hemat %.1f%%, asumsi 8 bit/karakter)%n",
                teks.length() * 8, encoded.length(), 100 - encoded.length() * 100.0 / (teks.length() * 8));
    }

    static String label(HNode n) {
        return n.daun() ? "'" + n.huruf + "'(" + n.frek + ")" : "node(" + n.frek + ")";
    }
}
