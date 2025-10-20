package app;

import java.util.HashMap;
import java.util.Map;

public class MapForEachApp {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("name", "John Doe");
        map.put("email", "john.doe@example.com");
        map.put("city", "New York");

        System.out.println("--- Using forEach on entrySet ---");
        map.entrySet().forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));

        System.out.println("--- Using forEach on keySet ---");
        map.keySet().forEach(key -> System.out.println(key + ": " + map.get(key)));

        System.out.println("--- Using forEach on values ---");
        map.values().forEach(value -> System.out.println("Value: " + value));

        System.out.println("--- Using forEach with lambda ---");
        map.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}