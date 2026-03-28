class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BSTRangePrint {

    public static void printInRange(Node root, int k1, int k2) {
        if (root == null) {
            return;
        }

        // Case 1: Node lies in range
        if (root.data >= k1 && root.data <= k2) {
            printInRange(root.left, k1, k2);
            System.out.print(root.data + " ");
            printInRange(root.right, k1, k2);
        }
        // Case 2: Node smaller than range
        else if (root.data < k1) {
            printInRange(root.right, k1, k2);
        }
        // Case 3: Node greater than range
        else {
            printInRange(root.left, k1, k2);
        }
    }

    // Sample BST creation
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
        int[] values = {8, 5, 3, 6, 10, 11, 14};

        for (int val : values) {
            root = insert(root, val);
        }

        int k1 = 5, k2 = 10;
        System.out.print("Nodes in range: ");
        printInRange(root, k1, k2);
    }
}