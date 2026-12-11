package Lab_52To55;

import java.util.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
            new Student(1, "Rahul", 85),
            new Student(2, "Aman", 45),
            new Student(3, "Priya", 90),
            new Student(4, "Karan", 65),
            new Student(5, "Neha", 35)
        );

        // Traditional Loop
        System.out.println("Using Traditional Loop:");

        for (Student s : students) {

            if (s.marks >= 60) {
                System.out.println(s);
            }
        }

        // Stream API - filter()
        System.out.println("\nUsing Stream API:");

        students.stream()
                .filter(s -> s.marks >= 60)
                .forEach(System.out::println);

        // map() operation
        System.out.println("\nStudent Names in Uppercase:");

        students.stream()
                .map(s -> s.name.toUpperCase())
                .forEach(System.out::println);

        // sorted() operation
        System.out.println("\nSorted by Marks:");

        students.stream()
                .sorted((s1, s2) ->
                    Integer.compare(s1.marks, s2.marks))
                .forEach(System.out::println);

        // count() operation
        long count = students.stream()
                .filter(s -> s.marks >= 60)
                .count();

        System.out.println("\nPassed Students: " + count);

        // collect() operation
        List<String> names = students.stream()
                .filter(s -> s.marks >= 60)
                .map(s -> s.name)
                .collect(Collectors.toList());

        System.out.println("\nPassed Student Names: " + names);
    }
}
