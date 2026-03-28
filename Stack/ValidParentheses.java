import java.util.*;

public class ValidParentheses {
    
    public static boolean isValid(String s){
        Stack<Character> stack=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            
            //opening brackets
            if(ch=='(' || ch=='{' || ch=='['){
                stack.push(ch);
            }

            //closing brackets
            else{
                if(stack.isEmpty()){
                    return false;
                }
                char top=stack.peek();
                if(ch==')' && top=='(' 
                || ch=='}' && top=='{' 
                || ch==']' && top=='['){
                    stack.pop();
                }
                else{
                    return false;
                }
                
            }
        }
            if(stack.isEmpty()){
                return true;
            }
            else{
                return false;
            }
        }
            
    

    public static void main(String[] args) {
        String str="({[[{[]}]]})";
        System.out.println(isValid(str));
    }    
}
