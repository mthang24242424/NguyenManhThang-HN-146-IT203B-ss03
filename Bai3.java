import java.util.List;
import java.util.Optional;

record User(String username, String email, String status) {}

class UserRepository {

    List<User> users = List.of(
            new User("alice", "alice@gmail.com", "ACTIVE"),
            new User("bob", "bob@yahoo.com", "INACTIVE"),
            new User("charlie", "charlie@gmail.com", "ACTIVE")
    );

    Optional<User> findUserByUsername(String username) {
        return users.stream()
                .filter(user -> user.username().equals(username))
                .findFirst();
    }
}

public class Bai3 {

    public static void main(String[] args) {

        UserRepository repo = new UserRepository();

        Optional<User> user = repo.findUserByUsername("alice");

        if (user.isPresent()) {
            System.out.println("Welcome " + user.get().username());
        } else {
            System.out.println("Guest login");
        }
    }
}