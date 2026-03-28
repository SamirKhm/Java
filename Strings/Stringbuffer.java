
public class Stringbuffer {

    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");
        
        sb.append(" Java");   // adds text at the end
        sb.insert(5, " World"); // inserts at position 5
        sb.reverse();         // reverses the entire text
        
        System.out.println(sb);
    }
}


