class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = this.right = null;
    }
}

public class SortedArrayToBST {

    public static Node createBST(int arr[], int st, int end) {
        // Base case
        if (st > end) {
            return null;
        }

        // Find middle element
        int mid = (st + end) / 2;

        // Create root node
        Node root = new Node(arr[mid]);

        // Recursively build left and right subtree
        root.left = createBST(arr, st, mid - 1);
        root.right = createBST(arr, mid + 1, end);

        return root;
    }

    // Inorder traversal (to verify BST)
    public static void inorder(Node root) {
        if (root == null) return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        int arr[] = {3, 5, 6, 8, 10, 11, 12};

        Node root = createBST(arr, 0, arr.length - 1);

        System.out.print("Inorder Traversal: ");
        inorder(root);
    }
}