public class SixthStep {
    public static void parseAndPrintNumber(String number) {
        int i = Integer.parseInt(number);
        System.out.println(i / 2);
    }
    public static boolean isPalindrome(String text){
        text = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        StringBuilder sb = new StringBuilder();
        sb.append(text);
        sb.reverse();
        return text.equals(sb.toString());
    }
    public static boolean isGmailOrOutlook(String email){
        return email.matches("[a-zA-Z0-9]+@gmail\\.com") || email.matches("[a-zA-Z0-9]+@outlook\\.com");
    }
}