import java.util.*;

public class QueueDeque {
    
    static class Queue {
        Deque<Integer> deque = new LinkedList<>();

        public void enqueue(int data) {
            deque.addLast(data);
        }

        public int dequeue() {
            if (deque.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return deque.removeFirst();
        }

        public int peek() {
            if (deque.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return deque.peekFirst();
        }

        public boolean isEmpty() {
            return deque.isEmpty();
        }

        public int size() {
            return deque.size();
        }
    }

    public static void main(String[] args) {
        Queue queue = new Queue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Front element: " + queue.peek());
        System.out.println("Dequeue element: " + queue.dequeue());
        System.out.println("Front element after dequeue: " + queue.peek());
        System.out.println("Queue size: " + queue.size());
    }
}
