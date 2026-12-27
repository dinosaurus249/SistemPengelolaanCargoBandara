package SistemCargoBandara.src;

import java.util.*;

public class Graph {
    static final String[] BANDARA = {"CGK", "SUB", "DPS", "UPG", "KNO", "BPN", "DJJ"};
    static int[][] graph = new int[7][7];


    static {
        rute(0, 1, 690);  rute(0, 4, 1390); rute(0, 5, 1240); rute(1, 2, 310);
        rute(1, 3, 800);  rute(1, 5, 800);  rute(2, 3, 620);  rute(5, 3, 520);
        rute(3, 6, 2200);
    }

    static void rute(int a, int b, int km) {
        graph[a][b] = graph[b][a] = km;     // jarak perkiraan (km)
    }

    static void dijkstra(String tujuan) {
        int t = Arrays.asList(BANDARA).indexOf(tujuan.toUpperCase());
        if (t < 0) {
            System.out.println("Kode bandara tidak dikenal.");
            return;
        }
        int[] jarak = new int[7], asal = new int[7];
        boolean[] selesai = new boolean[7];
        Arrays.fill(jarak, Integer.MAX_VALUE);
        jarak[0] = 0;   // berangkat dari CGK
        for (int i = 0; i < 7; i++) {
            int u = -1;
            for (int v = 0; v < 7; v++)
                if (!selesai[v] && (u < 0 || jarak[v] < jarak[u])) u = v;
            selesai[u] = true;
            for (int v = 0; v < 7; v++)
                if (graph[u][v] > 0 && jarak[u] + graph[u][v] < jarak[v]) {
                    jarak[v] = jarak[u] + graph[u][v];
                    asal[v] = u;
                }
        }
        String jalur = BANDARA[t];
        for (int v = t; v != 0; v = asal[v]) jalur = BANDARA[asal[v]] + " -> " + jalur;
        System.out.println("Rute terpendek: " + jalur + " (" + jarak[t] + " km)");
    }
}
