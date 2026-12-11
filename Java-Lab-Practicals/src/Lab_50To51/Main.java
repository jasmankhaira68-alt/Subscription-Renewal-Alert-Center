package Lab_50To51;


import java.util.ArrayList;
import java.util.Comparator;

public class Main {

    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        // Adding employees
        list.add(new Employee(1, "Rahul", 30000));
        list.add(new Employee(2, "Priya", 45000));
        list.add(new Employee(3, "Aman", 25000));
        list.add(new Employee(4, "Karan", 40000));

        // Display original list
        System.out.println("Original Employee List:");

        list.forEach(System.out::println);

        // Sorting using Lambda Expression
        list.sort((e1, e2) ->
            Double.compare(e1.getSalary(), e2.getSalary())
        );

        System.out.println("\nSorted by Salary:");

        list.forEach(System.out::println);

        // Sorting using Method Reference
        list.sort(Comparator.comparing(Employee::getName));

        System.out.println("\nSorted by Name:");

        list.forEach(System.out::println);
    }
}
