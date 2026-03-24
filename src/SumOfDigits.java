import java.math.BigInteger;
import java.util.Arrays;

public class SumOfDigits {

    // Returns sum of digits of a number
    public static int getCount(BigInteger n) {

        // Convert number to string and split into digits
        String[] arr = String.valueOf(n).split("");

        // Convert each digit to int and sum them
        return Arrays.stream(arr)
                .map(Integer::parseInt)
                .reduce(0, Integer::sum);
    }
}
