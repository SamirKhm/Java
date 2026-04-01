public class MergeSort{
    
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

    //create a linked list
    public void createLinkedList(){
        if(head!=null){
            return;
        }
        Node first=new Node(5);
        Node second=new Node(2);
        Node third=new Node(7);
        Node fourth=new Node(1);
        Node fifth=new Node(9);

        head=first;
        first.next=second;
        second.next=third;
        third.next=fourth;
        fourth.next=fifth;

        tail=fifth;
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

    public Node getMid(Node head){
        Node slow = head;
        Node fast=head.next;

        while(fast!= null && fast.next!=null ){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow; //middle node
    }

    public Node merge(Node head1,Node head2){
        Node mergeLL=new Node(-1);
        Node temp = mergeLL;

        while(head1!=null && head2!=null){
            if(head1.data<=head2.data){
                temp.next=head1;
                head1=head1.next;
                temp=temp.next;
            }
            else{
                temp.next=head2;
                head2=head2.next;
                temp=temp.next;
            }
        }
        while(head1!=null){
            temp.next=head1;
            head1=head1.next;
            temp=temp.next;
        }
        while(head2!=null){
            temp.next=head2;
            head2=head2.next;
            temp=temp.next;
        }
        return mergeLL.next;
    }

    public Node mergeSort(Node head){

        if(head == null || head.next==null){
            return head;
        }

        //find mid
        Node mid=getMid(head);

        //left and right head
        Node rightHead=mid.next;
        mid.next=null;
        Node newLeft=mergeSort(head);
        Node newRight=mergeSort(rightHead);

        // merge
        return merge(newLeft,newRight);
        
    }
    }


    public static void main(String[] args){
        Linked_List ll = new Linked_List();
        ll.createLinkedList();
        ll.printList();
        ll.head=ll.mergeSort(ll.head);
        ll.printList();
    }
}