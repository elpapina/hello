public class ThirdStep {
    public static char charExpression(int a) {
        return (char) ('a' + a);
    }

    public static byte getAgeDiff(byte age1, byte age2) {
        return (byte) (Math.max(age1, age2) - Math.min(age1, age2));
    }
}