import java.util.LinkedList;
import java.util.Queue;
public class StackTwoQueue {

    static Queue<Integer> queue1 = new LinkedList<>();
    static Queue<Integer> queue2 = new LinkedList<>();

    public static boolean isEmpty() {
        return queue1.isEmpty() && queue2.isEmpty();
    }

    public static void push(int data){
        if(!queue1.isEmpty()){
            queue1.add(data);
        } else {
            queue2.add(data);
        }
    }

    public static int pop() {
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }

        int top=-1;


        //case 1: queue1 is not empty
        if(!queue1.isEmpty()){
            while(!queue1.isEmpty()){
                top = queue1.remove();
                if(queue1.isEmpty()){
                    break;
                }
                queue2.add(top);
            }
        }
        else{
            while(!queue2.isEmpty()){
                top = queue2.remove();
                if(queue2.isEmpty()){
                    break;
                }
                queue1.add(top);
            }
        }
        return top;

    }

    public static int peek() {
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }

        int top=-1;


        //case 1: queue1 is not empty
        if(!queue1.isEmpty()){
            while(!queue1.isEmpty()){
                top = queue1.remove();
                
                queue2.add(top);
            }
        }
        else{
            while(!queue2.isEmpty()){
                top = queue2.remove();
                
                queue1.add(top);
            }
        }
        return top;
    }

    public static void main(String[] args) {
        StackTwoQueue stack = new StackTwoQueue();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        
        while(!stack.isEmpty()){
            System.out.println(stack.peek());
            stack.pop();
        }
                       
    }
    
}
