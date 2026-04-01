class IncDec {

    // Increment: 1 to 10
    static void printInc(int n) {
        if (n > 10) {
            return; // base case
        }
        System.out.print(n + " ");
        printInc(n + 1); // recursive call
    }

    // Decrement: 10 to 1
    static void printDec(int n) {
        if (n < 1) {
            return; // base case
        }
        System.out.print(n + " ");
        printDec(n - 1); // recursive call
    }

    public static void main(String[] args) {

        System.out.println("Increment from 1 to 10:");
        printInc(1);

        System.out.println("\nDecrement from 10 to 1:");
        printDec(10);
    }
}

