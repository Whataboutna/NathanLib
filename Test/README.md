# Dokumentasi Pengujian (`Test/MainApp.java`)

Folder `Test/` berisi program demo utama untuk menguji seluruh struktur data dan algoritma yang sudah dikemas di dalam **`AlgodatLib.jar`**.

## Isi Folder `Test/`

```text
Test/
├── AlgodatLib.jar     # File library gabungan seluruh package (LinkedList, Queue, Sorting, Stack, Tree, Graph)
├── MainApp.java       # Kode sumber utama untuk menguji semua modul
├── MainApp.class      # Bytecode hasil kompilasi MainApp.java
└── README.md          # Dokumentasi pengujian ini
```

---

## Cara Menjalankan Pengujian

Buka terminal (PowerShell / Command Prompt) di dalam folder `Test/`, lalu jalankan perintah berikut:

```powershell
javac -cp ".;AlgodatLib.jar" MainApp.java
java -cp ".;AlgodatLib.jar" MainApp
```

*(Untuk Linux/macOS, ganti `;` menjadi `:` yaitu `".:AlgodatLib.jar"`).*

---

## Penjelasan Tiap Bagian Pengujian di `MainApp.java`

### 1. Import Library
Di bagian paling atas `MainApp.java`, seluruh package diimpor dari `AlgodatLib.jar` menggunakan *wildcard* (`*`):
```java
import LinkedList.*;
import Queue.*;
import Sorting.*;
import Stack.*;
import Tree.*;
import Graph.*;
```

### 2. Test Linked List
* Membuat objek `listAsli` dari class `linkedList`.
* Menambahkan 5 data acak secara berurutan: `40`, `10`, `50`, `20`, `30` menggunakan `add()`.
* Menampilkan isi awal list dengan `print()`.
* Menghapus nilai `50` menggunakan `delete(50)` sehingga tersisa `40`, `10`, `20`, `30`.

### 3. Test Sorting (dengan `.copy()`)
* Menggunakan `listAsli.copy()` untuk menduplikasi data sisa (`40`, `10`, `20`, `30`) ke 5 objek berbeda sebelum diurutkan oleh `BubbleSort`, `InsertionSort`, `MergeSort`, `QuickSort`, dan `SelectionSort`.
* Tujuannya agar perubahan *in-place* pada satu algoritma tidak memengaruhi data uji untuk algoritma berikutnya.

### 4. Test Queue (FIFO)
* Membuat objek `Queue` dengan kapasitas maksimal `3`.
* Memasukkan data `100`, `200`, `300` dengan `enqueue()`.
* Menampilkan seluruh isi antrean (`tampilkan()`), melihat elemen terdepan (`peek()`), mengeluarkan elemen terdepan (`dequeue()`), lalu menampilkan sisa antrean.

### 5. Test Stack (Infix to Postfix)
* Mengonversi ekspresi matematika `"(A + B) * C - D ^ 2"` ke notasi Postfix menggunakan `InfixToPostfixConverter.ubahKePostfix(ekspresi)`.

### 6. Test Binary Search Tree (BST)
* Membuat objek `BinarySearchTree` dan memasukkan 7 node: `50`, `30`, `70`, `20`, `40`, `60`, `80`.
* Menampilkan hasil traversal: `tampilkanInorder()`, `tampilkanPreorder()`, dan `tampilkanPostorder()`.
* Melakukan pencarian `search(40)` dan `search(99)`, serta mengecek nilai ekstrem dengan `findMin()` dan `findMax()`.
* Menghapus node `30` (`delete(30)`) lalu menampilkan ulang hasil *Inorder*.

### 7. Test Graph, Dijkstra & Prim
* Membuat objek `Graph(5, false)` (kapasitas 5 simpul, `false` menandakan *undirected graph* / tidak berarah).
* Menambahkan sisi berbobot: `A-B (4)`, `A-C (2)`, `B-D (5)`, dan `C-D (1)`.
* Menampilkan struktur graph (`tampilkan()`), lalu menjalankan penelusuran `bfs("A")` dan `dfs("A")`.
* Menghitung jarak terpendek dari `A` ke semua simpul (`Dijkstra.hitungJarak(graph, "A")`) dan jalur terpendek dari `A` ke `D` (`Dijkstra.jalurTerpendek(graph, "A", "D")`).
* Membangun *Minimum Spanning Tree* mulai dari simpul `A` (`Prim.hitungMST(graph, "A")`).

---

## Ringkasan Hasil Akhir (Output)

Saat `MainApp.java` dijalankan tanpa error, output di terminal akan terbagi secara berurutan menjadi 6 bagian:

```text
=== 1. TEST LINKED LIST ===
Isi awal       : 40 -> 10 -> 50 -> 20 -> 30
Setelah hapus 50: 40 -> 10 -> 20 -> 30

=== 2. TEST SORTING (DENGAN COPY) ===
Bubble Sort    : 10 -> 20 -> 30 -> 40
Insertion Sort : 10 -> 20 -> 30 -> 40
Merge Sort     : 10 -> 20 -> 30 -> 40
Quick Sort     : 10 -> 20 -> 30 -> 40
Selection Sort : 10 -> 20 -> 30 -> 40

=== 3. TEST QUEUE ===
[Isi antrean: 100, 200, 300]
[Elemen terdepan (peek): 100]
[Dequeue mengeluarkan: 100]
[Sisa antrean: 200, 300]

=== 4. TEST STACK (INFIX TO POSTFIX) ===
Infix   : (A + B) * C - D ^ 2
Postfix : AB+C*D2^-

=== 5. TEST BINARY SEARCH TREE ===
Inorder   : 20 30 40 50 60 70 80
Preorder  : 50 30 20 40 70 60 80
Postorder : 20 40 30 60 80 70 50
Cari 40 : true
Cari 99 : false
Nilai Min : 20
Nilai Max : 80
Setelah hapus 30:
Inorder   : 20 40 50 60 70 80

=== 6. TEST GRAPH ===
[Tampilan adjacency matrix / daftar tetangga untuk A, B, C, D]
[Hasil traversal BFS dari A]
[Hasil traversal DFS dari A]

=== TEST DIJKSTRA & PRIM ===
[Jarak terpendek dari A: A=0, C=2, D=3, B=4]
[Jalur terpendek A -> D: A -> C -> D (total jarak: 3)]
[Minimum Spanning Tree (Prim dari A): A-C (2), C-D (1), A-B (4), total bobot: 7]
```
