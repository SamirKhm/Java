
public class Linked_List{
    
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

    //Methods

    //add first
    public void addFirst(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
            return;
        }

        newNode.next=head;
        head=newNode;
    }

    //add last
    public void addLast(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
            return;
        }

        tail.next=newNode;
        tail=newNode;
    }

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

    // Add a node at a specific position
    public void addAtPosition(int data,int pos){
        Node newNode= new Node(data);
        if(pos==1){
            newNode.next=head;
            head=newNode;
            return;
        }
        Node current=head;
        for(int i=1;i<pos-1;i++){
            current=current.next;
        }
        newNode.next=current.next;
        current.next=newNode;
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

    // Remove first
    public void removeFirst(){
        if(head==null){
            return;
        }
        head=head.next;
    }

    // Remove last
    public void removeLast(){
        if(head==null){
            return;
        }
        if(head.next==null){
            head=null;
            return;
        }
        Node current=head;
        while(current.next.next!=null){
            current=current.next;
        }
        current.next=null;
    }

    // search for an element(recursive)
    public int searchRecursive(Node current,int key,int pos){
        if(current==null){
            return -1; // not found
        }
        if(current.data==key){
            return pos;
        }
        return searchRecursive(current.next,key,pos+1);
    }

    // reverse the linked list
    public void reverse(){
        Node prev=null;
        Node current=tail=head;
        Node next=null;
        while(current!=null){
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        head=prev;
    }

    // delete nth node from end
    public void deleteNthFromEnd(int n){
        int size=size();
        if(n>size){
            return; // n is greater than the size of the list
        }
        if(n==size){
            head=head.next; // delete the head node
            return;
        }
        Node current=head;
        for(int i=1;i<size-n;i++){
            current=current.next;
        }
        current.next=current.next.next; // skip the nth node from end
    }


    // search for an element(iterative)
    public int search(int key){
        if(head==null){
            return -1; // not found
        }
        Node current=head;
        int pos=1;
        while(current!=null){
            if(current.data==key){
                return pos;
            }
            current=current.next;
            pos++;
        }
        return -1; // not found
    }

    // add a node at the end of the linked list
    public void addAtEnd(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;
    }

    // check palindrome
    public boolean isPalindrome(){
        if(head==null || head.next==null){
            return true; // empty list or single node is a palindrome
        }
        // find the middle node
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        // reverse the second half of the list
        Node prev=null;
        Node current=slow;
        Node next=null;
        while(current!=null){
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        // compare the first half and the reversed second half
        Node left=head;
        Node right=prev; // head of the reversed second half
        while(right!=null){
            if(left.data!=right.data){
                return false; // not a palindrome
            }
            left=left.next;
            right=right.next;
        }
        return true; // is a palindrome
    }

    // find the middle node - slow fast approach
    public Node findMiddle(){
        if(head==null){
            return null;
        }
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow; // middle node
    }
    

    public static void main(String[] args) {
        Linked_List ll = new Linked_List();
        
        ll.createLinkedList();
        // System.out.println("Linked List after creation:");
        // ll.printList();
        // ll.deleteNthFromEnd(2);
        // ll.printList();
        System.out.println(ll.isPalindrome());
    }
}