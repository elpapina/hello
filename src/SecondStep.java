public class SecondStep {
    public int drawsMonitorsCounter(int monitors, int programmers) {
        return monitors % programmers;
    }

    public double priceCalculation(double price, int count) {
        return price * count;
    }

    public static void calcCircleRadius(double area) {
        double P = Math.PI;
        double radiusSqrt = area / P;
        double radius = Math.sqrt(radiusSqrt);
        System.out.printf("%.3f", radius);
    }
}