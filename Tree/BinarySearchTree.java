package Tree;

public class BinarySearchTree {
    private TreeNode root;

    public BinarySearchTree() {
        this.root = null;
    }

    public TreeNode getRoot() {
        return root;
    }

    // Tambah data ke dalam BST
    public void insert(int value) {
        root = insertRec(root, value);
    }

    private TreeNode insertRec(TreeNode curr, int value) {
        if (curr == null) {
            return new TreeNode(value);
        }

        if (value < curr.getValue()) {
            curr.setLeft(insertRec(curr.getLeft(), value));
        } else if (value > curr.getValue()) {
            curr.setRight(insertRec(curr.getRight(), value));
        }
        return curr;
    }

    // Cari data di dalam BST
    public boolean search(int value) {
        return searchRec(root, value);
    }

    private boolean searchRec(TreeNode curr, int value) {
        if (curr == null) {
            return false;
        }
        if (value == curr.getValue()) {
            return true;
        }
        return value < curr.getValue()
                ? searchRec(curr.getLeft(), value)
                : searchRec(curr.getRight(), value);
    }

    // Hapus data berdasarkan nilai
    public void delete(int value) {
        root = deleteRec(root, value);
    }

    private TreeNode deleteRec(TreeNode curr, int value) {
        if (curr == null) {
            return null;
        }

        if (value < curr.getValue()) {
            curr.setLeft(deleteRec(curr.getLeft(), value));
        } else if (value > curr.getValue()) {
            curr.setRight(deleteRec(curr.getRight(), value));
        } else {
            // Node tidak punya anak atau hanya 1 anak
            if (curr.getLeft() == null) {
                return curr.getRight();
            } else if (curr.getRight() == null) {
                return curr.getLeft();
            }

            // Node punya 2 anak, ambil nilai terkecil dari kanan
            int nilaiTerkecil = cariMinRec(curr.getRight());
            curr.setValue(nilaiTerkecil);
            curr.setRight(deleteRec(curr.getRight(), nilaiTerkecil));
        }
        return curr;
    }

    // Cari nilai terkecil
    public int findMin() {
        if (root == null) {
            System.out.println("Tree kosong!");
            return -1;
        }
        return cariMinRec(root);
    }

    private int cariMinRec(TreeNode curr) {
        while (curr.getLeft() != null) {
            curr = curr.getLeft();
        }
        return curr.getValue();
    }

    // Cari nilai terbesar
    public int findMax() {
        if (root == null) {
            System.out.println("Tree kosong!");
            return -1;
        }
        TreeNode curr = root;
        while (curr.getRight() != null) {
            curr = curr.getRight();
        }
        return curr.getValue();
    }

    // Tampilkan secara Inorder (Kiri -> Root -> Kanan)
    public void tampilkanInorder() {
        if (root == null) {
            System.out.println("Tree kosong!");
            return;
        }
        System.out.print("Inorder   : ");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(TreeNode curr) {
        if (curr != null) {
            inorderRec(curr.getLeft());
            System.out.print(curr.getValue() + " ");
            inorderRec(curr.getRight());
        }
    }

    // Tampilkan secara Preorder (Root -> Kiri -> Kanan)
    public void tampilkanPreorder() {
        if (root == null) {
            System.out.println("Tree kosong!");
            return;
        }
        System.out.print("Preorder  : ");
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(TreeNode curr) {
        if (curr != null) {
            System.out.print(curr.getValue() + " ");
            preorderRec(curr.getLeft());
            preorderRec(curr.getRight());
        }
    }

    // Tampilkan secara Postorder (Kiri -> Kanan -> Root)
    public void tampilkanPostorder() {
        if (root == null) {
            System.out.println("Tree kosong!");
            return;
        }
        System.out.print("Postorder : ");
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(TreeNode curr) {
        if (curr != null) {
            postorderRec(curr.getLeft());
            postorderRec(curr.getRight());
            System.out.print(curr.getValue() + " ");
        }
    }
}