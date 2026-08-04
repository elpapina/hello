import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserStreamExamples {
    public static void domashking(List<User> users) {
        List<String> emails = users.stream()
                .filter(user -> user.getAge() > 25)
                .map(User::getEmail)
                .sorted()
                .collect(Collectors.toList());

        Optional<User> oldestUser = users.stream()
                .max(Comparator.comparingInt(User::getAge));

        boolean hasAdmin = users.stream()
                .anyMatch(user -> "ADMIN".equalsIgnoreCase(user.getRole()));

        Map<String, List<User>> usersByRole = users.stream()
                .collect(Collectors.groupingBy(User::getRole));

        String allNames = users.stream()
                .map(User::getName)
                .collect(Collectors.joining(", "));
    }
}
