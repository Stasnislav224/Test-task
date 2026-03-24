import java.math.BigInteger;

public class GetFactorial {

    // This method returns factorial of a number
    public static BigInteger factorial(int n) {

        // Use BigInteger because numbers can be very large
        BigInteger fact = BigInteger.ONE;

        //Multiply numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            fact = fact.multiply(BigInteger.valueOf(i));
        }

        return fact;
    }
}
