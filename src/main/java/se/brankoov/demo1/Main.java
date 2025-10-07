package se.brankoov.demo1;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        int x = 2;

        // Enhanced switch (returnerar värde direkt)
        String msg = switch (x) {
            case 1 -> "one";
            case 2 -> "two";
            default -> "other";
        };

        System.out.println("enhanced: " + msg);









        //Classic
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
