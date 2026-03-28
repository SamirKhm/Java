
import java.util.Stack;

public class ReverseString {
    
    public static void reverseString(String str){
        Stack<Character> stack = new Stack<>();
        int idx=0;
        while(idx<str.length()){
            stack.push(str.charAt(idx));
            idx++;
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        System.out.println(sb.toString());

    }
    public static void main(String[] args) {
        reverseString("Hello");
    }    
}
