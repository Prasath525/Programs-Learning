package random;

import java.util.*;
import java.util.stream.*;

public class LambdaStreamExample {

    public static void main(String[] args) {

        // Student names with marks
        Map<String, Integer> students = new HashMap<>();
        students.put("prasath", 75);
        students.put("kumar", 45);
        students.put("sanjay", 60);
        students.put("arun", 30);
        students.put("vijay", 85);

        // Lambda + Stream
        students.entrySet().stream()                // source
                .filter(s -> s.getValue() >= 50)    // lambda (filter condition)
                .map(s -> s.getKey().toUpperCase()) // lambda (transform)
                .sorted()                            // intermediate operation
                .forEach(System.out::println);      // terminal operation
    }
}
