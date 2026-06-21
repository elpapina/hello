import java.math.BigInteger;

public class FourthStep {
    public static boolean isWeekend(String weekday) {
        return switch (weekday) {
            case "Saturday", "Sunday" -> true;
            default -> false;
        };
    }

    public static boolean isWeekend(int weekDayNumber) {
        if (weekDayNumber <= 5) {
            return false;
        } else {
            return true;
        }
    }

    public static String checkWeekend(String weekday) {
        return (weekday.equals("Saturday") || weekday.equals("Sunday"))
                ? "Ура, выходной!"
                : "Надо ещё поработать";
    }

    public int determineGroup(int age) {
        return (age >= 7 && age <= 13) ? 1
                : (age >= 14 && age <= 17) ? 2
                  : (age >= 18 && age <= 65) ? 3
                    : -1;
    }

    public static BigInteger factorial(int value){
        BigInteger result = BigInteger.ONE;
        for (int i = 1; i <= value; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }
}