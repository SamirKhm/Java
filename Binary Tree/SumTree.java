class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = this.right = null;
    }
}

public class SumTree {

    // Transform to Sum Tree
    public static int transform(Node root) {
        if (root == null) {
            return 0;
        }

        // Recursively get sum of left and right subtrees
        int leftChild = transform(root.left);
        int rightChild = transform(root.right);

        // Store old value
        int oldValue = root.data;

        // Calculate new value
        int newLeft = (root.left == null) ? 0 : root.left.data;
        int newRight = (root.right == null) ? 0 : root.right.data;

        root.data = newLeft + leftChild + newRight + rightChild;

        return oldValue;
    }

    // Preorder traversal
    public static void preorder(Node root) {
        if (root == null) return;

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        /*
                10
               /  \
              5    3
             / \    \
            2   1    4
        */

        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(3);
        root.left.left = new Node(2);
        root.left.right = new Node(1);
        root.right.right = new Node(4);

        transform(root);

        System.out.print("Preorder of Sum Tree: ");
        preorder(root);
    }
}