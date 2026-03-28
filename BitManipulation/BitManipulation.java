public class BitManipulation {

    // 1️⃣ Bitwise AND
    public static int bitwiseAnd(int a, int b) {
        return a & b;
    }

    // 2️⃣ Bitwise OR
    public static int bitwiseOr(int a, int b) {
        return a | b;
    }

    // 3️⃣ Bitwise XOR
    public static int bitwiseXor(int a, int b) {
        return a ^ b;
    }

    // 4️⃣ 1's Complement
    public static int onesComplement(int a) {
        return ~a;
    }

    // 5️⃣ Left Shift
    public static int leftShift(int a, int n) {
        return a << n;
    }

    // 6️⃣ Right Shift
    public static int rightShift(int a, int n) {
        return a >> n;
    }

    // 7️⃣ Check if Even or Odd
    public static boolean isEven(int num) {
        return (num & 1) == 0;
    }

    // 8️⃣ Get i-th Bit
    public static int getIthBit(int n, int i) {
        int bitMask = 1 << i;
        return (n & bitMask) != 0 ? 1 : 0;
    }

    // 9️⃣ Set i-th Bit
    public static int setIthBit(int n, int i) {
        int bitMask = 1 << i;
        return n | bitMask;
    }

    // 🔟 Clear i-th Bit
    public static int clearIthBit(int n, int i) {
        int bitMask = ~(1 << i);
        return n & bitMask;
    }

    // 1️⃣1️⃣ Update i-th Bit (set to 0 or 1)
    public static int updateIthBit(int n, int i, int newBit) {

        // if(newBit==0){
        //     return clearIthBit(n, i);
        // }
        // else{
        //     return setIthBit(n, i);
        // }

        n = clearIthBit(n, i); // clear i-th bit first
        int bitMask = newBit << i;
        return n | bitMask;
    }

    // 1️⃣2️⃣ Clear last i bits
    public static int clearLastIBits(int n, int i) {
        int bitMask = (~0) << i;
        return n & bitMask;
    }

    // 1️⃣3️⃣ Clear range of bits (from i to j)
    public static int clearRangeOfBits(int n, int i, int j) {
        int left = (~0) << (j + 1);
        int right = (1 << i) - 1;
        int bitMask = left | right;
        return n & bitMask;
    }

    // 1️⃣4️⃣ Count set (1) bits
    public static int countSetBits(int n) {
        int count = 0;
        while (n > 0) {
            count += (n & 1);
            n >>= 1;
        }
        return count;
    }

    // 🔹 Main Function to Test All
    public static void main(String[] args) {
        int a = 5;  // 0101
        int b = 3;  // 0011
        int n = 29; // 11101

        System.out.println("a = " + a + " (" + Integer.toBinaryString(a) + ")");
        System.out.println("b = " + b + " (" + Integer.toBinaryString(b) + ")");
        System.out.println();

        System.out.println("a & b = " + bitwiseAnd(a, b));
        System.out.println("a | b = " + bitwiseOr(a, b));
        System.out.println("a ^ b = " + bitwiseXor(a, b));
        System.out.println("~a = " + onesComplement(a));
        System.out.println("a << 1 = " + leftShift(a, 1));
        System.out.println("a >> 1 = " + rightShift(a, 1));

        int num = 7;
        System.out.println(num + (isEven(num) ? " is Even" : " is Odd"));

        int i = 3, j = 4;
        System.out.println("i-th bit of a (" + i + "): " + getIthBit(a, i));
        System.out.println("After setting " + i + "th bit: " + setIthBit(a, i));
        System.out.println("After clearing " + i + "th bit: " + clearIthBit(n, i));
        System.out.println("After updating " + i + "th bit to 1: " + updateIthBit(n, i, 1));
        System.out.println("After clearing last " + i + " bits: " + clearLastIBits(n, i));
        System.out.println("After clearing bits from " + i + " to " + j + ": " + clearRangeOfBits(n, i, j));
        System.out.println("Number of set bits in " + n + ": " + countSetBits(n));
    }
}
