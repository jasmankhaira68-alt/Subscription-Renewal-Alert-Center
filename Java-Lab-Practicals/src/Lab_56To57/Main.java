package Lab_56To57;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(

            new Employee(1, "Rahul", "IT", 50000),
            new Employee(2, "Aman", "HR", 30000),
            new Employee(3, "Priya", "IT", 60000),
            new Employee(4, "Neha", "Finance", 40000),
            new Employee(5, "Karan", "HR", 25000)
        );

        // Display all employees
        System.out.println("Employee Records:");

        employees.forEach(System.out::println);

        // 1. Grouping employees by department
        System.out.println("\nGrouping by Department:");

        Map<String, List<Employee>> groups =
            employees.stream().collect(
                Collectors.groupingBy(e -> e.department)
            );

        System.out.println(groups);

        // 2. Partitioning employees by salary
        System.out.println("\nPartitioning by Salary:");

        Map<Boolean, List<Employee>> parts =
            employees.stream().collect(
                Collectors.partitioningBy(e -> e.salary >= 40000)
            );

        System.out.println("Salary 40000 or above: " + parts.get(true));
        System.out.println("Salary below 40000: " + parts.get(false));

        // 3. Counting employees
        long count = employees.stream().collect(
            Collectors.counting()
        );

        System.out.println("\nTotal Employees: " + count);

        // Counting employees in each department
        Map<String, Long> deptCount =
            employees.stream().collect(
                Collectors.groupingBy(
                    e -> e.department,
                    Collectors.counting()
                )
            );

        System.out.println("Department Count: " + deptCount);

        // 4. Summarizing salaries
        DoubleSummaryStatistics stats =
            employees.stream().collect(
                Collectors.summarizingDouble(e -> e.salary)
            );

        System.out.println("\nSalary Summary:");
        System.out.println("Count: " + stats.getCount());
        System.out.println("Sum: " + stats.getSum());
        System.out.println("Average: " + stats.getAverage());
        System.out.println("Minimum: " + stats.getMin());
        System.out.println("Maximum: " + stats.getMax());
    }
}
