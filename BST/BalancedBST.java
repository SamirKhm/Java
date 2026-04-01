import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BalancedBST {

    // Step 1: Store inorder traversal
    public static void getInorder(Node root, ArrayList<Integer> inorder) {
        if (root == null) return;

        getInorder(root.left, inorder);
        inorder.add(root.data);
        getInorder(root.right, inorder);
    }

    // Step 2: Convert sorted array to balanced BST
    public static Node createBST(ArrayList<Integer> inorder, int st, int end) {
        if (st > end) return null;

        int mid = (st + end) / 2;
        Node root = new Node(inorder.get(mid));

        root.left = createBST(inorder, st, mid - 1);
        root.right = createBST(inorder, mid + 1, end);

        return root;
    }

    // Main function to balance BST
    public static Node balanceBST(Node root) {
        // Step 1: inorder
        ArrayList<Integer> inorder = new ArrayList<>();
        getInorder(root, inorder);

        // Step 2: build balanced BST
        return createBST(inorder, 0, inorder.size() - 1);
    }

    // Helper: Preorder print (to check)
    public static void preorder(Node root) {
        if (root == null) return;

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        // Example: Unbalanced BST
        Node root = new Node(8);
        root.left = new Node(6);
        root.left.left = new Node(5);
        root.left.left.left = new Node(3);

        // Convert to balanced BST
        root = balanceBST(root);

        // Print result
        preorder(root);
    }
}