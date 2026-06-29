public class FirstDRY {
    public static boolean isWeekend(String dayName) {
        return switch (dayName) {
            case "Saturday", "Sunday" -> true;
            default -> false;
        };
    }

    public static int weekendCount(String[] days) {
        int counter = 0;
        for (int i = 0; i < days.length; i++) {
            String dayName = days[i];
            if (isWeekend(dayName)) {
                counter++;
            }
        }
        return counter;
    }

    public static int weekdayCount(String[] days) {
        return days.length - FirstDRY.weekendCount(days);
    }
}
