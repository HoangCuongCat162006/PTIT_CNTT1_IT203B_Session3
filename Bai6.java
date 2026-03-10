package Session3;

import java.util.List;

record BaiViet(String tieuDe, List<String> tags) {
}
public class Bai6 {
    public static void main(String[] args) {
        List<BaiViet> danhSach = List.of(
                new BaiViet("Java", List.of("java", "backend")),
                new BaiViet("Python", List.of("python", "data"))
        );

        List<String> tatCaTags = danhSach.stream()
                .flatMap(baiViet -> baiViet.tags().stream())
                .toList();

        System.out.println(tatCaTags);
    }
}

