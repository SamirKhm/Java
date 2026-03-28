import java.util.*;

public class Dequeue {
    public static void main(String[] args) {
        Deque<Integer> deque = new LinkedList<>();
        
        // Adding elements to the front and back of the deque
        deque.addFirst(1);
        deque.addLast(2);

        // Removing elements from the front and back of the deque
        int front = deque.removeFirst(); // Removes 1
        int back = deque.removeLast(); // Removes 2

        // Printing the removed elements
        System.out.println("Removed from front: " + front);
        System.out.println("Removed from back: " + back);

        // Checking if the deque is empty
        System.out.println("Is the deque empty? " + deque.isEmpty());

        //add last
        deque.addLast(3);

        // remove last
        int last = deque.removeLast(); // Removes 3
        System.out.println("Removed from back: " + last);

        // get first and last elements
        deque.addFirst(4);
        int first = deque.getFirst(); // Gets 4
        System.out.println("First element: " + first);
    }
}
