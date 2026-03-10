public class Bai1 {

    record User(String username, String email, String status) {}

    public static void main(String[] args) {

        java.util.List<User> users = java.util.List.of(
                new User("alice", "alice@gmail.com", "ACTIVE"),
                new User("bob", "bob@gmail.com", "INACTIVE"),
                new User("charlie", "charlie@gmail.com", "ACTIVE")
        );

        users.forEach(user ->
                System.out.println(user.username() + " - " + user.email() + " - " + user.status())
        );
    }
}