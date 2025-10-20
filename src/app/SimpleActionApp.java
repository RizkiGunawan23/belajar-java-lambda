package app;

import data.SimpleAction;

public class SimpleActionApp {
    public static void main(String[] args) {
        SimpleAction simpleAction1 = new SimpleAction() {
            @Override
            public String action(String name) {
                return name;
            }
        };
        System.out.println(simpleAction1.action("Rizki"));

        SimpleAction simpleAction2 = (name) -> {
            return name;
        };
        System.out.println(simpleAction2.action("Rizki"));

        SimpleAction simpleAction3 = (name) -> name;
        System.out.println(simpleAction3.action("Rizki"));

        SimpleAction simpleAction4 = name -> name;
        System.out.println(simpleAction4.action("Rizki"));
    }
}