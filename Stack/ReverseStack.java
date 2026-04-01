import java.util.Stack;

public class ReverseStack{
 
    public void pushAtBottom(Stack<Integer> s,int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top=s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    public void reverseStack(Stack<Integer> Stack){

        if(Stack.isEmpty()){
            return;
        }

        int top=Stack.pop();
        reverseStack(Stack);
        pushAtBottom(Stack, top);

    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        System.out.println("Original Stack: " + stack);

        ReverseStack rs = new ReverseStack();
        rs.reverseStack(stack);

        System.out.println("Reversed Stack: " + stack);
    }

}