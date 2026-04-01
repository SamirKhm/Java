class Inc_nTO1 {

    static void printInc(int n) {
        if (n == 0) {
            return; // base case
        }

        printInc(n - 1);   // recursive call
        System.out.print(n + " "); // print while returning
    }

    public static void main(String[] args) {
        int n = 10;
        printInc(n);
    }
}
