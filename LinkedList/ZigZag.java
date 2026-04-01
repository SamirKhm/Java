public class ZigZag{
    
    public static class Linked_List{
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

    
    public Node getMid(Node head){
        Node slow = head;
        Node fast=head.next;

        while(fast!= null && fast.next!=null ){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow; //middle node
    }

    public void ZigZag(){
        //find mid
        Node slow = head;
        Node fast=head.next;

        while(fast!= null && fast.next!=null ){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node mid=slow;

        // reverse 2nd half
        Node current=mid.next;
        mid.next=null;
        
        Node prev=null;
        Node next=null;
        while(current!=null){
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        Node left=head;
        Node right=prev;
        Node nextL,nextR;



        // alt merge - zig zag
        while(left !=null && right!=null){
            nextL=left.next;
            left.next=right;
            nextR=right.next;
            right.next=nextL;

            left=nextL;
            right=nextR;
        }
    
    }

    //create a linked list
    public void createLinkedList(){
        if(head!=null){
            return;
        }
        Node first=new Node(1);
        Node second=new Node(2);
        Node third=new Node(3);
        Node fourth=new Node(4);
        Node fifth=new Node(5);
        Node Sixth=new Node(6);

        head=first;
        first.next=second;
        second.next=third;
        third.next=fourth;
        fourth.next=fifth;
        fifth.next=Sixth;

        tail=Sixth;
    }

    // Print the linked list
    public void printList() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    // Size of the linked list
    public int size(){
        Node current=head;
        int count=0;
        while(current!=null){
            count++;
            current=current.next;
        }
        return count;
    }
   }


    public static void main(String[] args){
        Linked_List ll = new Linked_List();
        ll.createLinkedList();
        ll.printList();
        ll.ZigZag();
        ll.printList();
    }
}