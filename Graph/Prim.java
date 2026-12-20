package Graph;

public class Prim {

    // Cari Minimum Spanning Tree (MST) mulai dari simpul tertentu
    public static void hitungMST(Graph graph, String mulai) {
        int n = graph.getJumlahSimpul();
        int indeksMulai = graph.cariIndeks(mulai);
        if (indeksMulai == -1) {
            System.out.println("Vertex tidak ditemukan!");
            return;
        }

        int[] key = new int[n];
        int[] parent = new int[n];
        boolean[] masukMST = new boolean[n];

        for (int i = 0; i < n; i++) {
            key[i] = Integer.MAX_VALUE;
            parent[i] = -1;
            masukMST[i] = false;
        }
        key[indeksMulai] = 0;

        for (int count = 0; count < n - 1; count++) {
            int u = cariKeyMin(key, masukMST, n);
            if (u == -1) break;
            masukMST[u] = true;

            for (int v = 0; v < n; v++) {
                int bobot = graph.getBobot(u, v);
                if (bobot != 0 && !masukMST[v] && bobot < key[v]) {
                    parent[v] = u;
                    key[v] = bobot;
                }
            }
        }

        int totalBobot = 0;
        System.out.println("Minimum Spanning Tree (Prim) dari " + mulai + ":");
        for (int i = 0; i < n; i++) {
            if (parent[i] != -1) {
                int bobot = graph.getBobot(parent[i], i);
                System.out.println("  " + graph.getSimpul(parent[i]) + " - " + graph.getSimpul(i) + " (bobot: " + bobot + ")");
                totalBobot += bobot;
            }
        }
        System.out.println("Total bobot MST: " + totalBobot);
    }

    private static int cariKeyMin(int[] key, boolean[] masukMST, int n) {
        int min = Integer.MAX_VALUE;
        int indeksMin = -1;

        for (int i = 0; i < n; i++) {
            if (!masukMST[i] && key[i] < min) {
                min = key[i];
                indeksMin = i;
            }
        }
        return indeksMin;
    }
}