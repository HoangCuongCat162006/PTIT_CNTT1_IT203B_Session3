package Session3;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

record TaiKhoan(String username, String email) {
}
public class Bai4 {
    public static void main(String[] args) {
        List<TaiKhoan> danhSach = List.of(
                new TaiKhoan("alice", "alice1@gmail.com"),
                new TaiKhoan("bob", "bob@gmail.com"),
                new TaiKhoan("alice", "alice2@gmail.com"),
                new TaiKhoan("charlie", "charlie@gmail.com"),
                new TaiKhoan("bob", "bob2@yahoo.com")
        );

        List<TaiKhoan> khongTrungLap = new ArrayList<>(
                danhSach.stream()
                        .collect(Collectors.toMap(
                                TaiKhoan::username,
                                taiKhoan -> taiKhoan,
                                (cu, moi) -> cu,
                                LinkedHashMap::new
                        ))
                        .values()
        );

        khongTrungLap.forEach(System.out::println);
    }
}

