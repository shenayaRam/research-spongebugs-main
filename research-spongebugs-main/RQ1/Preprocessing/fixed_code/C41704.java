public class C41704 {
    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private C41704() {
        // Do nothing here. 
    }

    public static int fib2(int n) {
        int a = 0;
        int b = 1;
        while (n-- > 0) {
            int t = b; // <-- to hold the original value of b.
            b = a + b;
            a = t;
        }
        return a;
    }

}