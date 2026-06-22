public class FifthStep {
    public static void printArray(int[] numbers) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < numbers.length; i++) {
            sb.append(numbers[i]);
            if (i < numbers.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        System.out.println(sb);
    }

    public static int[] getSubArrayBetween(int[] numbers, int start, int end) {
        int counter = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] >= start && numbers[i] <= end) {
                counter++;
            }
        }
        int[] subArray = new int[counter];
        int j = 0;
        for (int k = 0; k < numbers.length; k++) {
            if (numbers[k] >= start && numbers[k] <= end) {
                subArray[j] = numbers[k];
                j++;
            }
        }
        return subArray;
    }

}