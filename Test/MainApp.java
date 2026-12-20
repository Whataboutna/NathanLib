import LinkedList.*;
import Queue.*;
import Sorting.*;
import Stack.*;
import Tree.*;
import Graph.*;

public class MainApp {
    public static void main(String[] args) {
        // 1. Uji Linked List (add, delete, print, copy)
        System.out.println("=== 1. TEST LINKED LIST ===");
        linkedList listAsli = new linkedList();
        listAsli.add(40);
        listAsli.add(10);
        listAsli.add(50);
        listAsli.add(20);
        listAsli.add(30);

        System.out.print("Isi awal       : ");
        listAsli.print();

        listAsli.delete(50);
        System.out.print("Setelah hapus 50: ");
        listAsli.print();

        // 2. Uji Kelima Algoritma Sorting menggunakan .copy()
        System.out.println("\n=== 2. TEST SORTING (DENGAN COPY) ===");
        
        linkedList listBubble = listAsli.copy();
        BubbleSort.sort(listBubble);
        System.out.print("Bubble Sort    : ");
        listBubble.print();

        linkedList listInsertion = listAsli.copy();
        InsertionSort.sort(listInsertion);
        System.out.print("Insertion Sort : ");
        listInsertion.print();

        linkedList listMerge = listAsli.copy();
        MergeSort.sort(listMerge);
        System.out.print("Merge Sort     : ");
        listMerge.print();

        linkedList listQuick = listAsli.copy();
        QuickSort.sort(listQuick);
        System.out.print("Quick Sort     : ");
        listQuick.print();

        linkedList listSelection = listAsli.copy();
        SelectionSort.sort(listSelection);
        System.out.print("Selection Sort : ");
        listSelection.print();

        // 3. Uji Queue (kapasitas, enqueue, dequeue, peek, tampilkan)
        System.out.println("\n=== 3. TEST QUEUE ===");
        Queue queue = new Queue(3);
        queue.enqueue(100);
        queue.enqueue(200);
        queue.enqueue(300);
        queue.tampilkan();
        queue.peek();
        queue.dequeue();
        queue.tampilkan();

        // 4. Uji Stack (ubahKePostfix)
        System.out.println("\n=== 4. TEST STACK (INFIX TO POSTFIX) ===");
        String ekspresi = "(A + B) * C - D ^ 2";
        String hasilPostfix = InfixToPostfixConverter.ubahKePostfix(ekspresi);
        System.out.println("Infix   : " + ekspresi);
        System.out.println("Postfix : " + hasilPostfix);

        // 5. Uji Tree
        System.out.println("\n=== 5. TEST BINARY SEARCH TREE ===");
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        bst.tampilkanInorder();
        bst.tampilkanPreorder();
        bst.tampilkanPostorder();

        System.out.println("Cari 40 : " + bst.search(40));
        System.out.println("Cari 99 : " + bst.search(99));
        System.out.println("Nilai Min : " + bst.findMin());
        System.out.println("Nilai Max : " + bst.findMax());

        bst.delete(30);
        System.out.println("Setelah hapus 30:");
        bst.tampilkanInorder();

        // 6. Uji Graph
        System.out.println("\n=== 6. TEST GRAPH ===");
        Graph graph = new Graph(5, false); // kapasitas 5, false = undirected
        graph.addEdge("A", "B", 4);
        graph.addEdge("A", "C", 2);
        graph.addEdge("B", "D", 5);
        graph.addEdge("C", "D", 1);

        graph.tampilkan();
        graph.bfs("A");
        graph.dfs("A");

        System.out.println("\n=== TEST DIJKSTRA & PRIM ===");
        Dijkstra.hitungJarak(graph, "A");
        Dijkstra.jalurTerpendek(graph, "A", "D");
        Prim.hitungMST(graph, "A");
    }
}