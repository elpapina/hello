import model.User;
import service.UserService;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<User> users = List.of(
                new User(1L, "Alice", "alice@mail.com", "ADMIN", 30),
                new User(2L, "Bob", "bob@mail.com", "USER", 22),
                new User(3L, "Carol", "carol@mail.com", "USER", 28),
                new User(4L, "Dan", "dan@mail.com", "MODERATOR", 35)
        );

        UserService service = new UserService();

        System.out.println(service.getEmailsSortedForUsersOlderThan25(users));
        System.out.println(service.findOldestUser(users));
        System.out.println(service.hasAdmin(users));
        System.out.println(service.groupByRole(users));
        System.out.println(service.joinNames(users));
    }
}