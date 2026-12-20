package Graph;

public class Graph {
    private String[] simpul;
    private int[][] matriksBobot;
    private int jumlahSimpul;
    private int kapasitas;
    private boolean berarah;

    public Graph(int kapasitas, boolean berarah) {
        this.kapasitas = kapasitas;
        this.berarah = berarah;
        this.simpul = new String[kapasitas];
        this.matriksBobot = new int[kapasitas][kapasitas];
        this.jumlahSimpul = 0;
    }

    // Cari indeks simpul berdasarkan nama
    public int cariIndeks(String nama) {
        for (int i = 0; i < jumlahSimpul; i++) {
            if (simpul[i].equals(nama)) {
                return i;
            }
        }
        return -1;
    }

    // Tambah simpul (vertex) baru
    public void addVertex(String nama) {
        if (cariIndeks(nama) != -1) {
            return;
        }
        if (jumlahSimpul >= kapasitas) {
            System.out.println("Kapasitas graph penuh!");
            return;
        }
        simpul[jumlahSimpul] = nama;
        jumlahSimpul++;
    }

    // Tambah sisi (edge) dengan bobot
    public void addEdge(String asal, String tujuan, int bobot) {
        addVertex(asal);
        addVertex(tujuan);

        int i = cariIndeks(asal);
        int j = cariIndeks(tujuan);

        if (i == -1 || j == -1 || i == j) {
            return;
        }

        matriksBobot[i][j] = bobot;
        if (!berarah) {
            matriksBobot[j][i] = bobot;
        }
    }

    // Tampilkan isi graph dalam bentuk daftar tetangga
    public void tampilkan() {
        if (jumlahSimpul == 0) {
            System.out.println("Graph kosong!");
            return;
        }
        for (int i = 0; i < jumlahSimpul; i++) {
            System.out.print(simpul[i] + " -> ");
            boolean adaTetangga = false;
            for (int j = 0; j < jumlahSimpul; j++) {
                if (matriksBobot[i][j] != 0) {
                    System.out.print(simpul[j] + "(" + matriksBobot[i][j] + ") ");
                    adaTetangga = true;
                }
            }
            if (!adaTetangga) {
                System.out.print("-");
            }
            System.out.println();
        }
    }

    // Penelusuran Breadth-First Search (BFS) tanpa java.util
    public void bfs(String mulai) {
        int indeksMulai = cariIndeks(mulai);
        if (indeksMulai == -1) {
            System.out.println("Vertex tidak ditemukan!");
            return;
        }

        boolean[] dikunjungi = new boolean[jumlahSimpul];
        int[] antrean = new int[jumlahSimpul];
        int depan = 0;
        int belakang = 0;

        dikunjungi[indeksMulai] = true;
        antrean[belakang++] = indeksMulai;

        System.out.print("BFS : ");
        while (depan < belakang) {
            int curr = antrean[depan++];
            System.out.print(simpul[curr] + " ");

            for (int i = 0; i < jumlahSimpul; i++) {
                if (matriksBobot[curr][i] != 0 && !dikunjungi[i]) {
                    dikunjungi[i] = true;
                    antrean[belakang++] = i;
                }
            }
        }
        System.out.println();
    }

    // Penelusuran Depth-First Search (DFS)
    public void dfs(String mulai) {
        int indeksMulai = cariIndeks(mulai);
        if (indeksMulai == -1) {
            System.out.println("Vertex tidak ditemukan!");
            return;
        }

        boolean[] dikunjungi = new boolean[jumlahSimpul];
        System.out.print("DFS : ");
        dfsRec(indeksMulai, dikunjungi);
        System.out.println();
    }

    private void dfsRec(int curr, boolean[] dikunjungi) {
        dikunjungi[curr] = true;
        System.out.print(simpul[curr] + " ");

        for (int i = 0; i < jumlahSimpul; i++) {
            if (matriksBobot[curr][i] != 0 && !dikunjungi[i]) {
                dfsRec(i, dikunjungi);
            }
        }
    }

    // Getter untuk dipakai algoritma di file terpisah (Dijkstra & Prim)
    public String getSimpul(int indeks) {
        return simpul[indeks];
    }

    public int getBobot(int i, int j) {
        return matriksBobot[i][j];
    }

    public int getJumlahSimpul() {
        return jumlahSimpul;
    }
}