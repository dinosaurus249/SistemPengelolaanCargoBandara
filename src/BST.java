package SistemCargoBandara.src;

public class BST {
    static class Node {
        Kargo data;
        Node left, right;
        Node(Kargo data) { this.data = data; }
    }

    static Node root;

    static Node insert(Node n, Kargo k) {
        if (n == null) return new Node(k);
        if (k.id < n.data.id) n.left = insert(n.left, k);
        else n.right = insert(n.right, k);
        return n;
    }

    static void inorder(Node n) {
        if (n == null) return;
        inorder(n.left);
        System.out.println(n.data);
        inorder(n.right);
    }

    static void searchBST(int id) {
        Node n = root, pred = null, succ = null;
        System.out.print("Jalur pencarian: ");
        while (n != null && n.data.id != id) {
            System.out.print(n.data.id + " -> ");
            if (id < n.data.id) {
                succ = n;       // calon successor dari leluhur
                n = n.left;
            } else {
                pred = n;       // calon predecessor dari leluhur
                n = n.right;
            }
        }
        if (n == null) {
            System.out.println("ID tidak ditemukan");
            return;
        }
        System.out.println(n.data.id + " (ketemu)");
        if (n.left != null) {   // predecessor = terbesar di subtree kiri
            pred = n.left;
            while (pred.right != null) pred = pred.right;
        }
        if (n.right != null) {  // successor = terkecil di subtree kanan
            succ = n.right;
            while (succ.left != null) succ = succ.left;
        }
        Kargo.header();
        System.out.println(n.data);
        System.out.println("Predecessor: " + (pred == null ? "tidak ada" : pred.data.toString()));
        System.out.println("Successor  : " + (succ == null ? "tidak ada" : succ.data.toString()));
    }
}
