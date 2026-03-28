public class LCAOptimized {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    // LCA function
    public static Node lca(Node root, int n1, int n2) {
        // base case
        if (root == null) {
            return null;
        }

        // if current node matches any target
        if (root.data == n1 || root.data == n2) {
            return root;
        }

        // search in left & right
        Node leftLca = lca(root.left, n1, n2);
        Node rightLca = lca(root.right, n1, n2);

        // case 1: found in both sides → this is LCA
        if (leftLca != null && rightLca != null) {
            return root;
        }

        // case 2: found in one side
        return (leftLca != null) ? leftLca : rightLca;
    }

    public static void main(String[] args) {
        /*
                1
               / \
              2   3
             / \ / \
            4  5 6  7
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        Node result = lca(root, 4, 5);
        System.out.println("LCA = " + result.data);
    }
}