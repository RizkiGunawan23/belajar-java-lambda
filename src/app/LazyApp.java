package app;

import java.util.function.Supplier;

public class LazyApp {
    public static void main(String[] args) {
        System.out.println("=== Eager ===");
        testScoreEager(90, getName());
        testScoreEager(70, getName());
        System.out.println("=== Lazy ===");
        testScoreLazy(90, () -> getName());
        testScoreLazy(70, () -> getName());
    }

    public static void testScoreEager(int score, String name) {
        if (score > 80) {
            System.out.println("Selamat " + name + ", Anda lulus dengan nilai " + score);
        } else {
            System.out.println("Maaf Anda tidak lulus dengan nilai " + score);
        }
    }

    // Lazy ini dipakai ketika ada method yang prosesnya berat dan harus dipanggil
    // hanya ketika diperlukan
    // Contohnya pada kasus diatas, method getName() hanya dipanggil ketika score >
    // 80
    public static void testScoreLazy(int score, Supplier<String> name) {
        if (score > 80) {
            System.out.println("Selamat " + name.get() + ", Anda lulus dengan nilai " + score);
        } else {
            System.out.println("Maaf Anda tidak lulus dengan nilai " + score);
        }
    }

    public static String getName() {
        System.out.println("Method getName() dipanggil");
        return "Rizki";
    }
}