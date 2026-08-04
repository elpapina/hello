import model.User;
import service.UserService;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<User> users = List.of(
                new User(1L, "Алла", "alla@mail.com", "ADMIN", 30),
                new User(2L, "Кристина", "krist@mail.com", "USER", 22),
                new User(3L, "Иван", "ivan@mail.com", "USER", 28),
                new User(4L, "Екатерина", "kate@mail.com", "MODERATOR", 35)
        );

        UserService service = new UserService();

        System.out.println(service.getEmailsSortedForUsersOlderThan25(users));
        System.out.println(service.findOldestUser(users));
        System.out.println(service.hasAdmin(users));
        System.out.println(service.groupByRole(users));
        System.out.println(service.joinNames(users));
    }
}