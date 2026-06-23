import java.util.Arrays;

public class FifthStep345 {
    public static int[] getArrayCenter1(int[] numbers) {
        int len = numbers.length % 2 == 0 ? 2 : 1;
        int start = numbers.length / 2 - (len == 2 ? 1 : 0);
        int[] result = new int[len];
        for (int i = 0; i < len; i++) {
            result[i] = numbers[start + i];
        }
        return result;
    }

    public static int[] getArrayCenter2(int[] numbers) {
        int from = numbers.length % 2 == 0 ? numbers.length / 2 - 1 : numbers.length / 2;
        int to = numbers.length / 2 + 1;
        return Arrays.copyOfRange(numbers, from, to);
    }

    public static int[] mergeAndSort1(int[] first, int[] second) {
        int[] result = new int[first.length + second.length];
        for (int i = 0; i < first.length; i++) {
            result[i] = first[i];
        }
        for (int j = 0; j < second.length; j++) {
            result[j + first.length] = second[j];
        }
        for (int h = 0; h < first.length + second.length - 1; h++) {
            boolean swapped = false;
            for (int k = 0; k < first.length + second.length - 1; k++) {
                if (result[k] > result[k + 1]) {
                    int temp = result[k];
                    result[k] = result[k + 1];
                    result[k + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return result;
    }

    public static int[] mergeAndSort2(int[] first, int[] second) {
        int[] result = new int[first.length + second.length];
        System.arraycopy(first, 0, result, 0, first.length);
        System.arraycopy(second, 0, result, first.length, second.length);
        Arrays.sort(result);
        return result;
    }

    public static void printOddNumbers(int[] arr) {
        StringBuilder sb = new StringBuilder();
        boolean s = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 1) {
                if (s) {
                    sb.append("," + arr[i]);
                } else {
                    sb.append(arr[i]);
                    s = true;
                }
            }
        }
        System.out.println(sb);
    }
}