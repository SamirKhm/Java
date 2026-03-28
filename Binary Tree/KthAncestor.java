class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = this.right = null;
    }
}

public class KthAncestor {

    public static int KAncestor(Node root, int n, int k) {

        if (root == null) {
            return -1;
        }

        // If target node found
        if (root.data == n) {
            return 0;
        }

        int leftDist = KAncestor(root.left, n, k);
        int rightDist = KAncestor(root.right, n, k);

        // If not found in both sides
        if (leftDist == -1 && rightDist == -1) {
            return -1;
        }

        // Take max distance from either side
        int max = Math.max(leftDist, rightDist);

        // If current node is kth ancestor
        if (max + 1 == k) {
            System.out.println("Kth Ancestor: " + root.data);
        }

        return max + 1;
    }

    public static void main(String[] args) {

        /*
                 1
                / \
               2   3
              / \
             4   5
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        int n = 5;
        int k = 2;

        KAncestor(root, n, k);
    }
}