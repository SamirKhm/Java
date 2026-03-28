import java.util.*;

// Node structure
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

// Pair class
class Pair {
    Node node;
    int hd;

    Pair(Node node, int hd) {
        this.node = node;
        this.hd = hd;
    }
}

public class TopView {

    public static void topView(Node root) {
        if (root == null) return;

        // HashMap instead of TreeMap
        HashMap<Integer, Integer> map = new HashMap<>();

        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(root, 0));

        int minHD = 0, maxHD = 0;

        while (!queue.isEmpty()) {
            Pair temp = queue.poll();
            Node curr = temp.node;
            int hd = temp.hd;

            // Store first node at each HD
            if (!map.containsKey(hd)) {
                map.put(hd, curr.data);
            }

            // Track min and max HD
            minHD = Math.min(minHD, hd);
            maxHD = Math.max(maxHD, hd);

            if (curr.left != null) {
                queue.add(new Pair(curr.left, hd - 1));
            }

            if (curr.right != null) {
                queue.add(new Pair(curr.right, hd + 1));
            }
        }

        // Print from minHD to maxHD
        for (int i = minHD; i <= maxHD; i++) {
            System.out.print(map.get(i) + " ");
        }
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        topView(root);  // Output: 4 2 1 3 7
    }
}