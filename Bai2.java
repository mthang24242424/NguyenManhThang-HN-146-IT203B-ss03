public class Bai2 {

    record User(String username, String email, String status) {}

    public static void main(String[] args) {

        java.util.List<User> users = java.util.List.of(
                new User("alice", "alice@gmail.com", "ACTIVE"),
                new User("bob", "bob@yahoo.com", "INACTIVE"),
                new User("charlie", "charlie@gmail.com", "ACTIVE")
        );

        users.stream()
                .filter(user -> user.email().endsWith("@gmail.com"))
                .map(user -> user.username())
                .forEach(System.out::println);
    }
}