import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class PrintRootToLeaf {

    public static void printRootToLeaf(Node root, ArrayList<Integer> path) {
        if (root == null) {
            return;
        }

        // Step 1: Add current node to path
        path.add(root.data);

        // Step 2: If leaf node → print path
        if (root.left == null && root.right == null) {
            printPath(path);
        } else {
            // Step 3: Traverse left and right
            printRootToLeaf(root.left, path);
            printRootToLeaf(root.right, path);
        }

        // Step 4: Backtrack
        path.remove(path.size() - 1);
    }

    // Function to print the path
    public static void printPath(ArrayList<Integer> path) {
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i) + " -> ");
        }
        System.out.println("NULL");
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

        ArrayList<Integer> path = new ArrayList<>();
        printRootToLeaf(root, path);
    }
}