package app;

import java.util.Optional;

public class OptionalApp {
    public static void main(String[] args) {
        sayHello("Rizki");
        sayHello(null);
    }

    public static void sayHello(String name) {
        // String nameUpper = name.toUpperCase();
        // System.out.println("Hello " + nameUpper);

        // Optional digunakan ketika ada value yang bisa saja null agar terhindar dari
        // NullPointerException.
        Optional<String> optionalName = Optional.ofNullable(name);

        // Menggunakan map untuk memanipulasi value di dalam Optional jika ada isinya
        Optional<String> upperName = optionalName.map(nameParam -> nameParam.toUpperCase());

        // Jika ada isinya, tampilkan value tersebut
        upperName.ifPresent(value -> System.out.println("Hello " + value));

        System.out.println("---------------------");
        // Atau bisa menggunakan method chaining
        Optional.ofNullable(name)
                // .map(nameParam -> nameParam.toUpperCase())
                .map(String::toUpperCase)
                .ifPresent(value -> System.out.println("Hello " + value));
        // ifPresentOrElse hanya ada di Java 9 ke atas
        // .ifPresentOrElse(
        // value -> System.out.println("Hello " + value),
        // () -> System.out.println("Hello Stranger"));

        Optional<String> optionalNameChain = Optional.ofNullable(name);
        Optional<String> finalName = optionalNameChain.map(String::toUpperCase);

        if (finalName.isPresent()) {
            System.out.println("Hello " + finalName.get());
        } else {
            System.out.println("Hello Stranger");
        }

        System.out.println("---------------------");
        // Menggunakan orElse untuk memberikan nilai default jika tidak ada isinya
        String finalNameOrElse = Optional.ofNullable(name)
                .map(String::toUpperCase)
                .orElse("Orang Asing");
        System.out.println("Hello " + finalNameOrElse);
    }
}