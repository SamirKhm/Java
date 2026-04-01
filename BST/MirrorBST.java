class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class MirrorBST {

    // Function to create mirror
    public static Node createMirror(Node root) {
        if (root == null) {
            return null;
        }

        // Recursively mirror left and right
        Node leftMirror = createMirror(root.left);
        Node rightMirror = createMirror(root.right);

        // Swap
        root.left = rightMirror;
        root.right = leftMirror;

        return root;
    }

    // Preorder traversal (for checking)
    public static void preorder(Node root) {
        if (root == null) return;

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        /*
                8
               / \
              5   10
             / \    \
            3   6    11
        */

        Node root = new Node(8);
        root.left = new Node(5);
        root.right = new Node(10);
        root.left.left = new Node(3);
        root.left.right = new Node(6);
        root.right.right = new Node(11);

        System.out.print("Original (Preorder): ");
        preorder(root);

        createMirror(root);

        System.out.print("\nMirror (Preorder): ");
        preorder(root);
    }
}