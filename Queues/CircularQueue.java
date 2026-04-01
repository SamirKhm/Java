public class CircularQueue {

    static class CQueue{
        static int arr[];
        static int size;
        static int rear;
        static int front;

        CQueue(int n){
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }

        
        public static boolean isEmpty(){
            return rear == -1 && front == -1;
        }

        // isFull
        public static boolean isFull(){
            return (rear+1)%size == front;
        }
        
        //add
        public static void add(int data){
            if((rear+1)%size == front){
                System.out.println("Queue is full");
                return;
            }
            if(isEmpty()){
                rear = 0;
                front = 0;
            }else{
                rear = (rear + 1) % size;
            }
            arr[rear] = data;

        }

        //remove
        public static int remove(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            int res=  arr[front];
            if(rear == front){
                rear = -1;
                front = -1;
            }else{
                front = (front + 1) % size;
            }
            
            return res;
        }

        //peek
        public static int peek(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[front];
        }
    }
    public static void main(String[] args) {
        CQueue q = new CQueue(3);
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove());
        q.add(4);
        System.out.println(q.remove());
        q.add(5);

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
