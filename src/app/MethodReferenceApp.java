package app;

import java.util.function.Function;
import java.util.function.Predicate;

import util.StringUtil;

public class MethodReferenceApp {
    public static void main(String[] args) {
        // Predicate<String> predicateIsLowerCase = new Predicate<String>() {
        // @Override
        // public boolean test(String t) {
        // return StringUtil.isLowerCase(t);
        // }
        // };

        // Predicate<String> predicateIsLowerCase = value ->
        // StringUtil.isLowerCase(value);

        // Syarat method reference
        // 1. Static method
        // 2. Parameter harus sesuai dengan functional interface
        // Predicate<String> artinya menerima 1 parameter String
        // Method isLowerCase juga menerima 1 parameter String
        // Predicate<String> memakai method test yang mengembalikan boolean
        // Method isLowerCase juga mengembalikan boolean
        // Artinya, method isLowerCase sesuai dengan functional interface
        // Predicate<String>
        // Jadi, kita bisa menggunakan method reference
        // 3. Menggunakan ClassName::methodName
        Predicate<String> predicateIsLowerCase = StringUtil::isLowerCase;

        System.out.println(predicateIsLowerCase.test("Rizki Gunawan"));
        System.out.println(predicateIsLowerCase.test("rizki gunawan"));

        // Function<String, String> functionUpper = new Function<String, String>() {
        // @Override
        // public String apply(String value) {
        // return value.toUpperCase();
        // }
        // };
        // Function<String, String> functionUpper = value -> value.toUpperCase();

        // Method reference milik Parameter (di sini milik paramter value bertipe
        // String), method yang dipanggil adalah toUpperCase
        Function<String, String> functionUpper = String::toUpperCase;

        System.out.println(functionUpper.apply("rizki gunawan"));
    }

    public void run1() {
        Predicate<String> predicateIsLowerCase = this::isLowerCase;

        System.out.println(predicateIsLowerCase.test("Rizki Gunawan"));
        System.out.println(predicateIsLowerCase.test("rizki gunawan"));
    }

    public void run2() {
        MethodReferenceApp methodReferenceApp = new MethodReferenceApp();
        Predicate<String> predicateIsLowerCase = methodReferenceApp::isLowerCase;

        System.out.println(predicateIsLowerCase.test("Rizki Gunawan"));
        System.out.println(predicateIsLowerCase.test("rizki gunawan"));
    }

    public boolean isLowerCase(String value) {
        for (char c : value.toCharArray()) {
            // Jika ada karakter huruf besar, langsung kembalikan false
            if (Character.isUpperCase(c))
                return false;
        }

        return true;
    }
}