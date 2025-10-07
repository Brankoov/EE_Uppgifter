package se.brankoov.demo1;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        var n = new Nickname("Brankoov");
        System.out.println(n.value());
        //Inga setters. Record skapar automatiskt accessor-metoder som heter som fälten
        // (t.ex. value()), plus toString(), equals(), hashCode()
        // och en all-args-konstruktor.




//        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
//
//        int day = 1;
//        String result;
//
//        switch (day) {
//            case 1:
//                result = "Monday";
//                break;
//            case 2:
//                result = "Tuesday";
//                break;
//            case 3:
//                result = "Wednesday";
//                break;
//            default:
//                result = "Unknown";
//                break;
//        }
//        System.out.println(result);
   }
}
