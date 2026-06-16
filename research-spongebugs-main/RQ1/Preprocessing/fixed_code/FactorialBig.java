<issue description> Remove this "Integer" constructor (CODE_SMELL, major)</issue>


public class FactorialBig {
    public static BigInteger factorial(BigInteger n) {
        if (n.equals(BigInteger.ZERO))
            return BigInteger.ONE;
        else
            return n.multiply(factorial(n.subtract(BigInteger.ONE)));
    }
    public static void main(String[] args) {
        for (int n = 0; n < 20; n++) {
// Remove this "Integer" constructor (CODE_SMELL, major)
            BigInteger f = factorial(new BigInteger("" + n));
            System.out.printf("factorial(%2d) = %20s%n", n, f.toString());
        }
    }
}