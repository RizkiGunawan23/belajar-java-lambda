package app;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RemoveIfApp {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(Arrays.asList("Rizki", "Silent", "Gunawan"));
        names.forEach(System.out::println);
        names.removeIf(name -> name.length() > 5);

        System.out.println("-------------------");
        names.forEach(System.out::println);
    }
}