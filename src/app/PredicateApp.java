package app;

import java.util.function.Predicate;

public class PredicateApp {
    public static void main(String[] args) {
        Predicate<String> predicateCheckBlank = value -> value == null || value.trim().isEmpty();
        boolean isBlank = predicateCheckBlank.test("   Rizki Gunawan   ");
        System.out.println(isBlank);
    }
}