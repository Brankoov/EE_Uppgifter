package se.brankoov.demo1;


public class Main {
    public static void main(String[] args) {

        System.out.println(AnimalUtil.kind(new DogM()));
        System.out.println(AnimalUtil.kind(new Snake()));


        Animal a1 = new Dog();
        Animal a2 = new Cat();
        System.out.println(((Dog) a1).speak());
        System.out.println(((Cat) a2).speak());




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
