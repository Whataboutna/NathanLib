package Graph;

public class Dijkstra {

    // Hitung jarak terpendek dari simpul asal ke semua simpul
    public static void hitungJarak(Graph graph, String asal) {
        int n = graph.getJumlahSimpul();
        int indeksAsal = graph.cariIndeks(asal);
        if (indeksAsal == -1) {
            System.out.println("Vertex tidak ditemukan!");
            return;
        }

        int[] jarak = new int[n];
        boolean[] dikunjungi = new boolean[n];

        for (int i = 0; i < n; i++) {
            jarak[i] = Integer.MAX_VALUE;
            dikunjungi[i] = false;
        }
        jarak[indeksAsal] = 0;

        for (int count = 0; count < n - 1; count++) {
            int u = cariJarakMin(jarak, dikunjungi, n);
            if (u == -1) break;
            dikunjungi[u] = true;

            for (int v = 0; v < n; v++) {
                int bobot = graph.getBobot(u, v);
                if (!dikunjungi[v] && bobot != 0 && jarak[u] != Integer.MAX_VALUE
                        && jarak[u] + bobot < jarak[v]) {
                    jarak[v] = jarak[u] + bobot;
                }
            }
        }

        System.out.println("Jarak terpendek dari " + asal + ":");
        for (int i = 0; i < n; i++) {
            String hasil = (jarak[i] == Integer.MAX_VALUE) ? "Tidak terjangkau" : String.valueOf(jarak[i]);
            System.out.println("  -> " + graph.getSimpul(i) + " : " + hasil);
        }
    }

    // Cari dan tampilkan rute terpendek dari asal ke tujuan
    public static void jalurTerpendek(Graph graph, String asal, String tujuan) {
        int n = graph.getJumlahSimpul();
        int indeksAsal = graph.cariIndeks(asal);
        int indeksTujuan = graph.cariIndeks(tujuan);
        if (indeksAsal == -1 || indeksTujuan == -1) {
            System.out.println("Vertex tidak ditemukan!");
            return;
        }

        int[] jarak = new int[n];
        int[] parent = new int[n];
        boolean[] dikunjungi = new boolean[n];

        for (int i = 0; i < n; i++) {
            jarak[i] = Integer.MAX_VALUE;
            parent[i] = -1;
            dikunjungi[i] = false;
        }
        jarak[indeksAsal] = 0;

        for (int count = 0; count < n - 1; count++) {
            int u = cariJarakMin(jarak, dikunjungi, n);
            if (u == -1) break;
            dikunjungi[u] = true;

            for (int v = 0; v < n; v++) {
                int bobot = graph.getBobot(u, v);
                if (!dikunjungi[v] && bobot != 0 && jarak[u] != Integer.MAX_VALUE
                        && jarak[u] + bobot < jarak[v]) {
                    jarak[v] = jarak[u] + bobot;
                    parent[v] = u;
                }
            }
        }

        if (jarak[indeksTujuan] == Integer.MAX_VALUE) {
            System.out.println("Tidak ada jalur dari " + asal + " ke " + tujuan);
            return;
        }

        System.out.print("Rute terpendek (" + asal + " ke " + tujuan + "): ");
        tampilkanRute(graph, parent, indeksTujuan);
        System.out.println(" (Total bobot: " + jarak[indeksTujuan] + ")");
    }

    private static int cariJarakMin(int[] jarak, boolean[] dikunjungi, int n) {
        int min = Integer.MAX_VALUE;
        int indeksMin = -1;

        for (int i = 0; i < n; i++) {
            if (!dikunjungi[i] && jarak[i] < min) {
                min = jarak[i];
                indeksMin = i;
            }
        }
        return indeksMin;
    }

    private static void tampilkanRute(Graph graph, int[] parent, int curr) {
        if (parent[curr] != -1) {
            tampilkanRute(graph, parent, parent[curr]);
            System.out.print(" -> ");
        }
        System.out.print(graph.getSimpul(curr));
    }
}