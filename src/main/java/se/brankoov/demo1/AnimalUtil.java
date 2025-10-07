package se.brankoov.demo1;

public class AnimalUtil {
    public static String kind(IAnimal a) {
        if (a instanceof IMammal) return "mammal";
        if (a instanceof IReptile) return "reptile";
        return "unknown";
    }
}
