//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // создаём объект для нестатических методов
        SecondStep obj = new SecondStep();

        // задача 1: drawsMonitorsCounter
        int leftoverMonitors = obj.drawsMonitorsCounter(10, 3);
        System.out.println("Остаток мониторов: " + leftoverMonitors);

        // задача 2: priceCalculation
        double totalPrice = obj.priceCalculation(8.50, 2);
        System.out.println("Итоговая стоимость: " + totalPrice);

        // задача 3: calcCircleRadius (статический метод, без объекта)
        System.out.print("Радиус окружности: ");
        SecondStep.calcCircleRadius(123);

        byte varByte = 126;
        short varShort = -1_000;
        int varInt = -32_800;
        long varLong = 100_000_000_000L;
        float varFloat = 8.3f;
        double varDouble = 66.8;
        boolean varBoolean = true;
        char varChar = 'B';

        boolean result = FourthStep.isWeekend("Saturday");
        System.out.println(result);}
}