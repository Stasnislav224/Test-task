import java.math.BigInteger;

public class BracketCounter {

    // Returns number of valid bracket sequences
    public static int count(int n) {

        BigInteger numerator = GetFactorial.factorial(2 * n);
        BigInteger denominator = GetFactorial.factorial(n).multiply(GetFactorial.factorial(n));

        // Catalan formula: (2n)! / (n! * n! * (n + 1))
        BigInteger res = numerator
                .divide(denominator)
                .divide(BigInteger.valueOf(n + 1));

        // Parse to int
        return res.intValue();
    }
}
