package Session3;

import java.util.List;
import java.util.Optional;

record NguoiDung(String username, String email) {
}

public class Bai3 {
    public static void main(String[] args) {
        NguoiDungRepository repository = new NguoiDungRepository();

        Optional<NguoiDung> ketQua = repository.findUserByUsername("alice");

        if (ketQua.isPresent()) {
            ketQua.ifPresent(nguoiDung ->
                    System.out.println("Welcome " + nguoiDung.username()));
        } else {
            System.out.println(ketQua.map(NguoiDung::username).orElse("Guest") + " login");
        }
    }
}

class NguoiDungRepository {
    private final List<NguoiDung> users = List.of(
            new NguoiDung("alice", "alice@gmail.com"),
            new NguoiDung("bob", "bob@yahoo.com"),
            new NguoiDung("charlie", "charlie@gmail.com")
    );

    public Optional<NguoiDung> findUserByUsername(String username) {
        return users.stream()
                .filter(user -> user.username().equals(username))
                .findFirst();
    }
}