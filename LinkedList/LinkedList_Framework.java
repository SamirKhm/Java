import java.util.LinkedList;

public class LinkedList_Framework {
    
    public static void main(String[] args) {
        // create
    LinkedList<Integer> ll = new LinkedList<>();

    //add
    ll.addLast(1);
    ll.addLast(2);
    ll.addFirst(0);
    System.out.println(ll); // Output: [0, 1, 2]

    //remove
    ll.removeFirst(); // Removes 0
    System.out.println(ll); // Output: [1, 2]
    }
}
