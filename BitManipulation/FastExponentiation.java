public class FastExponentiation {

    public static long fastExpo(long a, long n) {
        long result = 1;

        while (n > 0) {
            // If the least significant bit (LSB) of n is 1
            if ((n & 1) != 0) {
                result *= a;
            }

            // Square the base
            a *= a;

            // Right shift n by 1 (divide exponent by 2)
            n >>= 1;
        }

        return result;
    }

    public static void main(String[] args) {
        long a = 3;
        long n = 13;

        System.out.println(a + "^" + n + " = " + fastExpo(a, n));
    }
}

