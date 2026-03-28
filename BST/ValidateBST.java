class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class ValidateBST {

    public static boolean isValidBST(Node root, Node min, Node max) {
        // Base case
        if (root == null) {
            return true;
        }

        // Check BST conditions
        if (min != null && root.data <= min.data) {
            return false;
        }

        if (max != null && root.data >= max.data) {
            return false;
        }

        // Check left and right subtree
        return isValidBST(root.left, min, root) &&
               isValidBST(root.right, root, max);
    }

    public static void main(String[] args) {
        /*
                8
               / \
              5   10
             / \    \
            3   6    11
                         \
                          14
        */

        Node root = new Node(8);
        root.left = new Node(5);
        root.right = new Node(10);
        root.left.left = new Node(3);
        root.left.right = new Node(6);
        root.right.right = new Node(11);
        root.right.right.right = new Node(14);

        if (isValidBST(root, null, null)) {
            System.out.println("Valid BST");
        } else {
            System.out.println("Not a BST");
        }
    }
}