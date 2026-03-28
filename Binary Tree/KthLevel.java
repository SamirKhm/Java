public class KthLevel {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // Function with node, current level, and k
    public static void printKthLevel(Node root, int level, int k) {
        if (root == null) {
            return;
        }

        if (level == k) {
            System.out.print(root.data + " ");
            return;
        }

        // Go to next level
        printKthLevel(root.left, level + 1, k);
        printKthLevel(root.right, level + 1, k);
    }

    public static void main(String[] args) {

        /*
                1
               / \
              2   3
             / \   \
            4   5   6
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        int k = 3;

        System.out.print("Nodes at level " + k + ": ");
        printKthLevel(root, 1, k);  // start level = 1
    }
}