import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<String> numbers = new LinkedList<>(List.of(scanner.nextLine().split("\\s+")));

        Iterator<String> it = numbers.iterator();
        int i = 0;
        while (it.hasNext()) {
            String element = it.next();
            if (i % 2 == 0) {
                it.remove();
            }
            i++;
        }

        Iterator<String> it2 = numbers.descendingIterator();
        while (it2.hasNext()) {
            System.out.print(it2.next()+ " ");
        }
    }


}



