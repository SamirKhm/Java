

public class toUpperCase {

  public static String toTitleCase(String str) {
        StringBuilder sb = new StringBuilder("");
        boolean capitalizeNext = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isWhitespace(ch)) {
                capitalizeNext = true;
                sb.append(ch);
            } else if (capitalizeNext) {
                sb.append(Character.toUpperCase(ch));
                capitalizeNext = false;
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

public static void main(String[] args) {
    String sentence = "i love java programming";
        System.out.println("Title Case: " + toTitleCase(sentence));

}    
}
