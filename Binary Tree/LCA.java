import java.util.*;

public class LCA {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    // Function to get path from root to given node
    public static boolean getPath(Node root, int n, ArrayList<Node> path) {
        if (root == null) {
            return false;
        }

        // add current node
        path.add(root);

        // if found
        if (root.data == n) {
            return true;
        }

        // check left or right
        if (getPath(root.left, n, path) || getPath(root.right, n, path)) {
            return true;
        }

        // not found → remove node
        path.remove(path.size() - 1);
        return false;
    }

    // Function to find LCA
    public static Node lca(Node root, int n1, int n2) {
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        // get both paths
        getPath(root, n1, path1);
        getPath(root, n2, path2);

        // compare paths
        int i = 0;
        for (; i < path1.size() && i < path2.size(); i++) {
            if (path1.get(i) != path2.get(i)) {
                break;
            }
        }

        // last common node
        return path1.get(i - 1);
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