# NathanLib (AlgodatLib)

Library struktur data dan algoritma berbahasa Java yang dikemas menjadi satu file `AlgodatLib.jar`. Seluruh implementasi dibuat secara manual (tanpa bergantung pada `java.util.*`) untuk memudahkan pemahaman konsep dasar Algoritma dan Struktur Data.

## Struktur Repository

```text
NathanLib/
├── Graph/
│   ├── Graph.java
│   ├── Dijkstra.java
│   └── Prim.java
├── LinkedList/
│   ├── Node.java
│   ├── Perlakuan.java
│   └── linkedList.java
├── Queue/
│   └── Queue.java
├── Sorting/
│   ├── BubbleSort.java
│   ├── InsertionSort.java
│   ├── MergeSort.java
│   ├── QuickSort.java
│   └── SelectionSort.java
├── Stack/
│   └── InfixToPostfixConverter.java
├── Tree/
│   ├── TreeNode.java
│   └── BinarySearchTree.java
├── Test/
│   ├── AlgodatLib.jar
│   ├── MainApp.java
│   └── MainApp.class
└── README.md
```

---

## Penjelasan Materi & Isi Kode

### 1. Linked List (`LinkedList/`)
Struktur data linear dinamis yang menyimpan elemen dalam bentuk simpul (*node*) yang saling terhubung melalui referensi/pointer.
* **`Node.java`** — Merepresentasikan satu elemen (simpul) dalam linked list yang menyimpan data dan penunjuk (`next`) ke simpul berikutnya.
* **`Perlakuan.java`** — Berisi operasi atau perlakuan dasar terhadap node/linked list.
* **`linkedList.java`** — Implementasi utama struktur data *Linked List* beserta operasi pengelolaan data (penambahan, pencetakan, dan `.copy()` untuk menduplikasi isi list tanpa mengubah data asli).

### 2. Sorting (`Sorting/`)
Kumpulan algoritma pengurutan data yang bekerja langsung (*in-place*) pada struktur `linkedList`:
* **`BubbleSort.java`** — Mengurutkan data dengan membandingkan dua elemen bersebelahan dan menukarnya jika urutannya salah secara berulang.
* **`InsertionSort.java`** — Mengurutkan data dengan menyisipkan setiap elemen ke posisi yang tepat pada bagian list yang sudah terurut.
* **`MergeSort.java`** — Algoritma *divide and conquer* yang membagi data menjadi dua bagian kecil, mengurutkannya secara rekursif, lalu menggabungkannya kembali.
* **`QuickSort.java`** — Algoritma *divide and conquer* yang memilih satu elemen sebagai *pivot*, mempartisi elemen yang lebih kecil/besar di kedua sisi, lalu mengurutkan tiap bagian secara rekursif.
* **`SelectionSort.java`** — Mencari nilai terkecil (atau terbesar) pada bagian yang belum terurut, lalu menukarnya ke posisi paling depan.

### 3. Queue (`Queue/`)
Struktur data linear berprinsip **FIFO** (*First In, First Out*)—elemen yang pertama kali masuk adalah yang pertama kali keluar.
* **`Queue.java`** — Implementasi antrean manual lengkap dengan operasi dasar memasukkan data (*enqueue*), mengeluarkan data (*dequeue*), dan menampilkan isi antrean.

### 4. Stack (`Stack/`)
Struktur data linear berprinsip **LIFO** (*Last In, First Out*)—elemen terakhir yang masuk adalah yang pertama kali keluar.
* **`InfixToPostfixConverter.java`** — Mengimplementasikan stack untuk mengonversi ekspresi matematika dari notasi **Infix** (misalnya `A + B * C`) menjadi notasi **Postfix** (misalnya `A B C * +`) sesuai prioritas operator dan tanda kurung.

### 5. Tree (`Tree/`)
Struktur data hierarkis berbentuk pohon biner di mana setiap simpul (*node*) memiliki maksimal dua anak (*left* dan *right*).
* **`TreeNode.java`** — Merepresentasikan satu simpul pohon biner yang menyimpan nilai integer serta referensi ke anak kiri (`left`) dan kanan (`right`).
* **`BinarySearchTree.java`** — Implementasi *Binary Search Tree* (BST) dengan aturan nilai di anak kiri lebih kecil dan anak kanan lebih besar. Menyediakan operasi:
  * `insert`, `delete`, dan `search`
  * Pencarian nilai ekstrem: `findMin()` dan `findMax()`
  * Penelusuran (*traversal*): `tampilkanInorder()`, `tampilkanPreorder()`, dan `tampilkanPostorder()`.

### 6. Graph (`Graph/`)
Struktur data non-linear yang terdiri dari simpul (*vertex*) dan sisi (*edge*) berbobot, diimplementasikan menggunakan **Adjacency Matrix** manual.
* **`Graph.java`** — Struktur utama graph (mendukung *directed* maupun *undirected graph*). Menyediakan `addVertex`, `addEdge`, `cariIndeks`, `tampilkan`, serta penelusuran **BFS** (*Breadth-First Search*) dan **DFS** (*Depth-First Search*).
* **`Dijkstra.java`** — Algoritma pencarian jarak dan jalur terpendek (*shortest path*) dari satu simpul asal ke simpul lainnya pada graph berbobot non-negatif (`hitungJarak`, `jalurTerpendek`).
* **`Prim.java`** — Algoritma untuk membangun *Minimum Spanning Tree* (MST) yaitu pohon rentang dengan total bobot sisi paling minimum yang menghubungkan seluruh simpul (`hitungMST`).

---

## Cara Menggunakan Library

### 1. Import Package
Tambahkan perintah `import` pada bagian paling atas file Java yang ingin menggunakan library ini:

```java
import LinkedList.linkedList;
import Queue.Queue;
import Sorting.BubbleSort;
import Sorting.InsertionSort;
import Sorting.MergeSort;
import Sorting.QuickSort;
import Sorting.SelectionSort;
import Stack.InfixToPostfixConverter;
import Tree.BinarySearchTree;
import Graph.Graph;
import Graph.Dijkstra;
import Graph.Prim;
```

### 2. Kompilasi & Jalankan Demo (`Test/MainApp.java`)
File demo **`MainApp.java`** dan **`AlgodatLib.jar`** sudah tersedia di dalam folder `Test/`. Untuk menjalankannya melalui terminal (PowerShell / Command Prompt):

```powershell
cd Test
javac -cp ".;AlgodatLib.jar" MainApp.java
java -cp ".;AlgodatLib.jar" MainApp
```

*(Untuk pengguna Linux/macOS, ganti tanda titik koma `;` dengan titik dua `:` menjadi `".:AlgodatLib.jar"`).*

### 3. Mengemas Ulang `AlgodatLib.jar`
Jika ada perubahan atau penambahan file `.java` di salah satu package, jalankan perintah berikut dari root folder `NathanLib` (PowerShell):

```powershell
Remove-Item -Recurse -Force build -ErrorAction SilentlyContinue
javac --release 17 -d build LinkedList/*.java Queue/*.java Sorting/*.java Stack/*.java Tree/*.java Graph/*.java
$jar = (Get-ChildItem "C:\Program Files\Java\*\bin\jar.exe" | Select-Object -First 1).FullName
& $jar cvf AlgodatLib.jar -C build .
```

Setelah selesai, salin file `AlgodatLib.jar` terbaru ke folder proyek pengujian (`Test/`) atau perbarui pada menu **Referenced Libraries** di VS Code.

---

## Contoh Demo (`MainApp.java`)

Di dalam `Test/MainApp.java`, seluruh modul diuji secara berurutan:
1. **Linked List & Sorting** — Menggunakan `.copy()` pada `listAsli` sebelum menjalankan `BubbleSort`, `InsertionSort`, `MergeSort`, `QuickSort`, dan `SelectionSort` agar setiap algoritma menguji data acak yang persis sama.
2. **Queue** — Pengujian antrean (enqueue, dequeue, dan menampilkan sisa elemen).
3. **Stack** — Konversi ekspresi matematika Infix ke Postfix menggunakan `InfixToPostfixConverter`.
4. **Binary Search Tree** — Operasi `insert`, traversal (Inorder, Preorder, Postorder), `search`, `findMin`, `findMax`, dan `delete`.
5. **Graph, Dijkstra & Prim** — Pembuatan graph berbobot, tampilan adjacency/tetangga, traversal BFS & DFS, perhitungan jarak/rute terpendek dengan `Dijkstra`, serta pembentukan MST dengan `Prim`.
