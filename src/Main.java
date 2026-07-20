import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
    }

    public static <T> Set<T> symmetricDifference(Set<? extends T> set1, Set<? extends T> set2){
        Set<T> result = new HashSet<>(set1);
        Set<T> onlyInSet2 = new HashSet<>(set2);
        result.removeAll(set2);
        onlyInSet2.removeAll(set1);
        result.addAll(onlyInSet2);
        return result;
    }

}



