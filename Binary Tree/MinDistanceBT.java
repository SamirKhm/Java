class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class MinDistanceBT {

    // Optimized LCA - O(n)
    public static Node lca(Node root, int n1, int n2) {
        if (root == null || root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftLca = lca(root.left, n1, n2);
        Node rightLca = lca(root.right, n1, n2);

        // If both sides return non-null, root is LCA
        if (leftLca != null && rightLca != null) {
            return root;
        }

        // Otherwise return non-null child
        return (leftLca != null) ? leftLca : rightLca;
    }

    // Distance from root to a node
    public static int lcaDist(Node root, int n) {
        if (root == null) {
            return -1;
        }

        if (root.data == n) {
            return 0;
        }

        int leftDist = lcaDist(root.left, n);
        int rightDist = lcaDist(root.right, n);

        if (leftDist == -1 && rightDist == -1) {
            return -1;
        } else if (leftDist == -1) {
            return rightDist + 1;
        } else {
            return leftDist + 1;
        }
    }

    // Minimum distance between two nodes
    public static int minDist(Node root, int n1, int n2) {
        Node lcaNode = lca(root, n1, n2);

        int d1 = lcaDist(lcaNode, n1);
        int d2 = lcaDist(lcaNode, n2);

        return d1 + d2;
    }

    public static void main(String[] args) {
        /*
                 1
               /   \
              2     3
             / \   / \
            4   5 6   7
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        int n1 = 4, n2 = 7;

        System.out.println("Minimum Distance = " + minDist(root, n1, n2));
    }
}