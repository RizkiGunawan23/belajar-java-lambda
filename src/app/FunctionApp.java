package app;

import java.util.function.Function;

public class FunctionApp {
    public static void main(String[] args) {
        Function<String, String> function = name -> "Hello " + name;
        System.out.println(function.apply("Rizki Gunawan"));
    }
}