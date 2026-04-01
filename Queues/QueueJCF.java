// Java Collection Framework
import java.util.*;

public class QueueJCF {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        // Queue<Integer> queue = new ArrayDeque<>(); // Another implementation of Queue
        queue.add(10);
        queue.add(20);
        queue.add(30);
        System.out.println(queue.remove()); // Output: 10
        System.out.println(queue.peek());   // Output: 20
    }
}
