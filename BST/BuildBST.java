class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BuildBST {

    // Insert function to build BST
    public static Node insert(Node root, int val) {
        if (root == null) {
            return new Node(val); // create new node
        }

        if (val < root.data) {
            root.left = insert(root.left, val);  // go left
        } else {
            root.right = insert(root.right, val); // go right
        }

        return root;
    }

    // Inorder traversal (prints sorted BST)
    public static void inorder(Node root) {
        if (root == null) return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        int values[] = {5, 1, 3, 4, 2, 7};

        Node root = null;

        // Build BST
        for (int val : values) {
            root = insert(root, val);
        }

        // Print BST (in sorted order)
        inorder(root);
    }
}