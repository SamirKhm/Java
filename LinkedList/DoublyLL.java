public class DoublyLL{
    
    public class Node{
        int data;
        Node next;
        Node prev;
    

    public Node (int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}
    public static Node head;
    public static Node tail;
    public static int size;

    //add first
    public void addFirst(int data){
        Node newNode=new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
    }

    //print
    public void print(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" <-> ");
            temp=temp.next;
        }
        System.out.print(" null");
        System.out.println();
    }

    // reverse DLL
    public void reverseDll(){
        Node curr=head;
        Node prev=null;
        Node next;
   
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            curr.prev=next;

            prev=curr;
            curr=next;
        }
        head=prev;
    }


    //remove first
    public void removeFirst(){
        if(head==null){
            
            return ;
        }
        if(size==1){
            head=tail=null;
            size--;
            return;
        }
        head=head.next;
        head.prev=null;
        size--;
        return;

    }

    
    public static void main(String[] args){
        DoublyLL dll=new DoublyLL();
        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);
        dll.print();
        // dll.removeFirst();
        // dll.print();
        dll.reverseDll();
        dll.print();
    }
}