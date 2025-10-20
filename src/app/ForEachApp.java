package app;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ForEachApp {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(Arrays.asList("Rizki", "Silent", "Gunawan"));
        names.forEach(name -> System.out.println(name));

        System.out.println("-------------------");

        names.forEach(System.out::println);
    }
}