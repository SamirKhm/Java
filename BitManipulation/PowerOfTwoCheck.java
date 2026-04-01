public class PowerOfTwoCheck {

    // Function to check if number is power of 2
    public static boolean isPowerOfTwo(int n) {
        // n should be positive and (n & (n-1)) should be 0
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        int num1 = 8;
        int num2 = 10;

        System.out.println(num1 + " is power of 2? " + isPowerOfTwo(num1));
        System.out.println(num2 + " is power of 2? " + isPowerOfTwo(num2));
    }
}

