import java.math.BigInteger;
import java.util.stream.LongStream;

public class Main {

    public static void main(String[] args) {
    }

    public static BigInteger factorial(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Аргумент не может быть отрицательным: " + value);
        }
        return LongStream
                .rangeClosed(1, value)
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ONE, BigInteger::multiply);
    }

}