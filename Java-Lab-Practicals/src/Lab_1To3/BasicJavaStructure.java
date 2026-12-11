package Lab_1To3;


import java.util.Scanner;

public class BasicJavaStructure {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Variables and data types
        String name;
        int a, b;
        double marks;
        char grade = 'A';
        boolean passed = true;

        // Taking input
        System.out.print("Enter your name: ");
        name = sc.nextLine();

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        System.out.print("Enter your marks: ");
        marks = sc.nextDouble();

        // Arithmetic operators
        System.out.println("\n--- Arithmetic Operations ---");
        System.out.println("Addition = " + (a + b));
        System.out.println("Subtraction = " + (a - b));
        System.out.println("Multiplication = " + (a * b));

        if (b != 0) {
            System.out.println("Division = " + (a / (double)b));
            System.out.println("Remainder = " + (a % b));
        } else {
            System.out.println("Division not possible");
        }

        // Relational operators
        System.out.println("\n--- Relational Operations ---");
        System.out.println("a is greater than b: " + (a > b));
        System.out.println("a is equal to b: " + (a == b));

        // Logical operator
        System.out.println("\n--- Logical Operation ---");
        System.out.println("Both numbers are positive: "
                + (a > 0 && b > 0));

        // Displaying data
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("Passed: " + passed);

        sc.close();
    }
}
