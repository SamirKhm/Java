import java.util.Arrays;


public class Anagram {

    public static void main(String[] args) {
        String str1 = "race";
        String str2 = "care";

        // Convert both strings to lowercase to handle case-insensitivity
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        // If lengths are different, they can't be anagrams
        if (str1.length() != str2.length()) {
            System.out.println("Not Anagrams");
            return;
        }

        // Convert strings to character arrays
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        // Sort both character arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare the sorted arrays
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("The strings are Anagrams.");
        } else {
            System.out.println("The strings are Not Anagrams.");
        }
    }
}


