
public class string {

    public static void printLetters(String str) {
        System.out.println("Letters in string:");
        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
         // 🔹 String Concatenation
        String first = "Apna";
        String last = "College";
        String fullName = first + " " + last;
        System.out.println("Concatenated String: " + fullName);
        
         // 🔹 Substring example
        String str = "HelloWorld";
        System.out.println("Substring (0,5): " + str.substring(0, 5));
        
        String x="Hello World";
        printLetters(x);
    }
    
}
