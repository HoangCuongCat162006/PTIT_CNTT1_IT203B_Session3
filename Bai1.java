package Session3;

record User(String username, String email, String status) {
}
public class Bai1 {
    public static void main(String[] args) {
        User user1 = new User("alice", "alice@gmail.com", "ACTIVE");
        User user2 = new User("bob", "bob@gmail.com", "INACTIVE");
        User user3 = new User("charlie", "charlie@gmail.com", "ACTIVE");

        java.util.List<User> users = java.util.List.of(user1, user2, user3);

        users.forEach(user ->
                System.out.println(
                        "username: " + user.username() +
                                ", email: " + user.email() +
                                ", status: " + user.status()
                )
        );
    }
}
