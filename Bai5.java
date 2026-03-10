package Session3;

import java.util.Comparator;
import java.util.List;

record ThanhVien(String username, String email) {
}

public class Bai5 {
    public static void main(String[] args) {
        List<ThanhVien> danhSach = List.of(
                new ThanhVien("alexander", "alex@gmail.com"),
                new ThanhVien("charlotte", "charlotte@gmail.com"),
                new ThanhVien("Benjamin", "benjamin@gmail.com"),
                new ThanhVien("bob", "bob@gmail.com"),
                new ThanhVien("anna", "anna@gmail.com")
        );

        danhSach.stream()
                .sorted(Comparator.comparingInt((ThanhVien tv) -> tv.username().length()).reversed())
                .limit(3)
                .map(ThanhVien::username)
                .forEach(System.out::println);
    }
}
