class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class SearchBST {

    // Search function
    public static boolean search(Node root, int key) {
        // Base case
        if (root == null) {
            return false;
        }

        // Found
        if (root.data == key) {
            return true;
        }

        // Go left
        if (key < root.data) {
            return search(root.left, key);
        } 
        // Go right
        else {
            return search(root.right, key);
        }
    }

    // Insert (for testing)
    public static Node insert(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }

        if (val < root.data) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }

        return root;
    }

    public static void main(String[] args) {
        Node root = null;

        int values[] = {5, 3, 7, 2, 4, 6, 8};
        for (int v : values) {
            root = insert(root, v);
        }

        int key = 4;

        if (search(root, key)) {
            System.out.println("Key found");
        } else {
            System.out.println("Key not found");
        }
    }
}