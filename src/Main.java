import java.util.function.UnaryOperator;

public class Main {

    public static void main(String[] args) {
    }

    public UnaryOperator<Integer> sqrt() {
        return x -> x * x;
    }

}