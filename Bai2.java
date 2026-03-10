package Session3;

import java.util.List;

record Us(String username,String email){
}
public class Bai2 {
    public static void main(String[] args) {
        List<Us> users = List.of(
                new Us("alice", "alice@gmail.com"),
                new Us("bob", "bob@yahoo.com"),
                new Us("charlie", "charlie@gmail.com")
        );

        users.stream()
                .filter(user -> user.email().endsWith("@gmail.com"))
                .map(Us::username)
                .forEach(System.out::println);
    }
}
