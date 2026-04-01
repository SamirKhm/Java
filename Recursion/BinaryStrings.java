public class BinaryStrings {

    public static void printBS(int n, int lastPlace, String str) {
        // base case
        if (n == 0) {
            System.out.println(str);
            return; // 🔥 IMPORTANT
        }

        // place 0
        printBS(n - 1, 0, str + "0");

        // place 1 only if lastPlace was 0
        if (lastPlace == 0) {
            printBS(n - 1, 1, str + "1");
        }
    }

    public static void main(String[] args) {
        printBS(3, 0, "");
    }
}
