public class Linked_List2 {
    
    // create a linked list
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

     //create a linked list
     public void createLinkedList(){
        if(head!=null){
            return;
        }
        Node first=new Node(1);
        Node second=new Node(2);
        Node third=new Node(3);

        head=first;
        first.next=second;
        second.next=third;
        tail=third;
    }

     // Print the linked list
     public void printList() {
        if (head == null) {
            System.out.println("The linked list is empty.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    //Detecting a cycle in a linked list using Floyd’s Tortoise and Hare algorithm
    public boolean hasCycle() {
        if (head == null) {
            return false; // An empty list cannot have a cycle
        }

        Node slow = head; // Tortoise
        Node fast = head; // Hare

        while (fast != null && fast.next != null) {
            slow = slow.next; // Move slow by 1 step
            fast = fast.next.next; // Move fast by 2 steps

            if (slow == fast) {
                return true; // A cycle is detected
            }
        }

        return false; // No cycle found
    }

    // Removing a cycle from a linked list
    public void removeCycle() {
        if (head == null) {
            return; // An empty list cannot have a cycle
        }

    Node slow = head;
    Node fast = head;
    boolean cycle = false;

    // Step 1: Detect cycle
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) {
            cycle = true;
            break;
        }
    }

    if (!cycle) return;

    // Step 2: Find start of cycle
    slow = head;
    Node prev = null;

    // Special case: cycle starts at head
    if (slow == fast) {
        while (fast.next != slow) {
            fast = fast.next;
        }
        fast.next = null;
        return;
    }

    // Normal case
    while (slow != fast) {
        prev = fast;
        slow = slow.next;
        fast = fast.next;
    }

    prev.next = null;
}
 

    // create a cycle in the linked list for testing
    public void createCycle() {
        if (head == null) {
            return; // An empty list cannot have a cycle
        }
        tail.next = head; // Create a cycle by connecting the tail to the head
    }

public static void main(String[] args) {
    Linked_List2 list = new Linked_List2();
    list.createLinkedList();
    System.out.println("Linked List:");
    list.printList();

    System.out.println("Does the linked list have a cycle? " + list.hasCycle());
    list.createCycle();
    System.out.println("Cycle created.");
    System.out.println("Does the linked list have a cycle? " + list.hasCycle());
    list.removeCycle();
    System.out.println("Cycle removed.");
    System.out.println("Does the linked list have a cycle? " + list.hasCycle());



}

}
