private C341811(int a) {
    this.a = a; // Replace this line with proper initialization logic.
}

public class C341811 {
 static int sumOfDigits(int a) {
        int m = a;
        int sum = 0;
        while (m > 0) {
            sum += m % 10; // Correct the syntax for using modulus operator.
            m /= 10;
        }
        return sum;
    }

}