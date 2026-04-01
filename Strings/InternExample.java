
public class InternExample {
    public static void main(String[] args) {
        String s1 = new String("Java");
        String s2 = "Java";

        System.out.println(s1 == s2); // false (different memory)
        
        String s3 = s1.intern(); // adds s1 to the pool (if not already)
        
        System.out.println(s2 == s3); // true (same reference from pool)
    }
}