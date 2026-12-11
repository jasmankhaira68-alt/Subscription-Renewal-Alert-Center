package Lab_6To7;


import java.util.Scanner;

public class Demo {

    static void checkAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        } else {
            System.out.println("You are eligible.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            checkAge(age);
        }

        catch (InvalidAgeException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        finally {
            System.out.println("Program execution completed.");
            sc.close();
        }
    }
}
