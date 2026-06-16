public class C338797 {
    private C338797() {
        throw new UnsupportedOperationException("This class cannot be instantiated.");
    }


    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; (i * i) <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}