public class FourthStep {
    public static boolean isWeekend(String weekday) {
        switch (weekday) {
            case "Monday":
            case "Tuesday":
            case "Wednesday":
            case "Thursday":
            case "Friday":
                System.out.println("False");
                return false;

            case "Saturday":
            case "Sunday":
                System.out.println("True");
                return true;

            default:
                System.out.println("Unknown");
                return false;
        }
    }
}