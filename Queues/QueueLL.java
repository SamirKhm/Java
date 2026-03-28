public class QueueLL {

    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    
    static class Queue {
        Node head = null;
        Node tail = null;

        public void add(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        public int remove() {
            if (head == null) {
                System.out.println("Queue is empty");
                return -1;
            }
            int frontData = head.data;
            head = head.next;
            return frontData;
        }

        public int peek() {
            if (head == null) {
                System.out.println("Queue is empty");
                return -1;
            }
            return head.data;
        }
    }

    public static void main(String[] args) {
        Queue queue = new Queue();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        System.out.println(queue.remove());
        System.out.println(queue.peek());
}
}