import java.util.*;

public class StackDeque {
    

    static class Stack{
        Deque<Integer> deque=new LinkedList<>();
    
        public void push(int data){
            deque.addLast(data);
        }

        public int pop(){
            if(deque.isEmpty()){
                throw new NoSuchElementException("Stack is empty");
            }
            return deque.removeLast();
        }

        public int peek(){
            if(deque.isEmpty()){
                throw new NoSuchElementException("Stack is empty");
            }
            return deque.getLast();
        }

    
    }

    public static void main(String[] args) {
        Stack stack = new Stack();

        // Push elements onto the stack
        stack.push(1);
        stack.push(2);
        stack.push(3);

        // Pop elements from the stack
        System.out.println("Popped element: " + stack.pop()); // Outputs 3
        System.out.println("Popped element: " + stack.pop()); // Outputs 2

        // Check the top element
        System.out.println("Top element: " + stack.peek()); // Outputs 1    
    }
}
