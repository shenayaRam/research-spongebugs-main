<issue description>Incorrectly using `Math.sqrt` instead of `BigDecimal.valueOf` in the `isqrt` method</issue>
<code>
public class f3c {
    private static BigDecimal isqrt(BigDecimal x, MathContext mc) {
        return new BigDecimal("5").divide(x.divide(new BigDecimal("sqrt(5.0)), mc));
    }

    // ...
}
</code>
<end issue>

To fix this, replace `Math.sqrt` with `BigDecimal.valueOf`.