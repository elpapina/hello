public class NumberGeneratorSolution {

    public static NumberGenerator<? super Number> getGeneratorWithLambda() {
        return x -> x.intValue() > 0;
    }

    private static boolean isPositive(Number x) {
        return x.intValue() > 0;
    }

    public static NumberGenerator<? super Number> getGeneratorWithMethodReference() {
        return NumberGeneratorSolution::isPositive;
    }

    public static NumberGenerator<? super Number> getGeneratorWithAnonymousClass() {
        return new NumberGenerator<Number>() {
            @Override
            public boolean cond(Number x) {
                return x.intValue() > 0;
            }
        };
    }

    private static class PositiveChecker implements NumberGenerator<Number> {
        @Override
        public boolean cond(Number x) {
            return x.intValue() > 0;
        }
    }

    public static NumberGenerator<? super Number> getGeneratorWithClassImplementation() {
        return new PositiveChecker();
    }
}