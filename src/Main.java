package SistemCargoBandara.src;

import java.util.*;

public class Main {
    static List<Kargo> daftar = new ArrayList<>();
    static Scanner in = new Scanner(System.in);

    static String input(String pesan) {
        System.out.print(pesan);
        if (!in.hasNextLine()) System.exit(0);
        return in.nextLine().trim();
    }

    static double angka(String pesan) {
        while (true) {
            try {
                double x = Double.parseDouble(input(pesan));
                if (x >= 0 && x <= 1000000) return x;
            } catch (NumberFormatException e) {
                // diulang di bawah
            }
            System.out.println("Masukkan angka yang valid (0 - 1000000).");
        }
    }

    static void tambah(Kargo k) {
        daftar.add(k);
        BST.root = BST.insert(BST.root, k);
    }

    static void tambahKargo() {
        int id = (int) angka("ID baru: ");
        for (Kargo k : daftar)
            if (k.id == id) {
                System.out.println("ID sudah dipakai.");
                return;
            }
        String barang = input("Nama barang: ");
        String tujuan = input("Tujuan (SUB/DPS/UPG/KNO/BPN/DJJ): ").toUpperCase();
        if (Arrays.asList(Graph.BANDARA).indexOf(tujuan) < 1) {
            System.out.println("Tujuan tidak valid.");
            return;
        }
        double berat = angka("Berat (kg): ");
        if (berat == 0) {
            System.out.println("Berat harus lebih dari 0.");
            return;
        }
        tambah(new Kargo(id, barang, tujuan, berat, (int) angka("Biaya (ribu Rp): ")));
        System.out.println("Data berhasil ditambahkan.");
    }

    public static void main(String[] args) {
        for (String baris : DataKargo.DATA) {
            String[] d = baris.split(",");
            tambah(new Kargo(Integer.parseInt(d[0]), d[1], d[2],
                    Double.parseDouble(d[3]), Integer.parseInt(d[4])));
        }
        while (true) {
            System.out.println("\n===== SISTEM PENGELOLAAN KARGO BANDARA =====");
            System.out.println("1. Tampilkan data kargo\n2. Tambah kargo\n3. Sorting\n4. Searching");
            System.out.println("5. Binary Search Tree\n6. SistemCargoBandara.src.Greedy (muat pesawat)\n7. SistemCargoBandara.src.Huffman Coding");
            System.out.println("8. SistemCargoBandara.src.Graph (rute terpendek)\n0. Keluar");
            switch (input("Pilih menu: ")) {
                case "1":
                    Kargo.tampil(daftar);
                    break;
                case "2":
                    tambahKargo();
                    break;
                case "3": {
                    String p = input("1. Berat ringan-berat (Merge Sort)\n2. Biaya termahal (Quick Sort)\nPilih: ");
                    List<Kargo> salinan = new ArrayList<>(daftar);
                    if (p.equals("1")) MergeSort.mergeSort(salinan, (x, y) -> Double.compare(x.berat, y.berat));
                    else if (p.equals("2")) QuickSort.quickSort(salinan, 0, salinan.size() - 1, (x, y) -> y.biaya - x.biaya);
                    else break;
                    Kargo.tampil(salinan);
                    break;
                }
                case "4": {
                    String p = input("1. Cari ID (Binary Search)\n2. Cari tujuan (Linear Search)\n3. Cari nama barang (Linear Search)\nPilih: ");
                    if (p.equals("1")) {
                        List<Kargo> urut = new ArrayList<>(daftar);
                        QuickSort.quickSort(urut, 0, urut.size() - 1, (x, y) -> x.id - y.id);
                        Kargo k = BinarySearch.binarySearch(urut, (int) angka("ID: "));
                        if (k == null) System.out.println("Data tidak ditemukan.");
                        else { Kargo.header(); System.out.println(k); }
                    } else if (p.equals("2")) {
                        Kargo.tampil(LinearSearch.cariTujuan(daftar, input("Kode tujuan: ")));
                    } else if (p.equals("3")) {
                        Kargo.tampil(LinearSearch.cariNama(daftar, input("Nama barang: ")));
                    }
                    break;
                }
                case "5": {
                    String p = input("1. Inorder\n2. Search + Predecessor + Successor\nPilih: ");
                    if (p.equals("1")) { Kargo.header(); BST.inorder(BST.root); }
                    else if (p.equals("2")) BST.searchBST((int) angka("ID: "));
                    break;
                }
                case "6": {
                    String tujuan = input("Tujuan penerbangan (SUB/DPS/UPG/KNO/BPN/DJJ): ");
                    Greedy.greedy(daftar, tujuan, angka("Kapasitas bagasi kargo (kg): "));
                    break;
                }
                case "7": {
                    int id = (int) angka("ID kargo yang di-encode: ");
                    Kargo hasil = null;
                    for (Kargo k : daftar)
                        if (k.id == id) hasil = k;
                    if (hasil == null) System.out.println("Data tidak ditemukan.");
                    else Huffman.huffman(hasil.id + "-" + hasil.barang.toUpperCase() + "-" + hasil.tujuan);
                    break;
                }
                case "8":
                    Graph.dijkstra(input("Tujuan dari CGK (SUB/DPS/UPG/KNO/BPN/DJJ): "));
                    break;
                case "0":
                    System.out.println("Terima kasih.");
                    return;
                default:
                    System.out.println("Menu tidak tersedia.");
            }
        }
    }
}
