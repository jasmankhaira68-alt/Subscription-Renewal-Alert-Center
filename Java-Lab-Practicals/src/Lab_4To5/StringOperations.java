package Lab_4To5;


import java.util.Scanner;

public class StringOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        // Length operation
        System.out.println("Length of first string: " + str1.length());

        // Substring operation
        if (str1.length() >= 3) {
            System.out.println("Substring: " + str1.substring(0, 3));
        } else {
            System.out.println("String is too short for substring");
        }

        // Concatenation operation
        String result = str1.concat(str2);

        System.out.println("Concatenated string: " + result);

        sc.close();
    }
}
