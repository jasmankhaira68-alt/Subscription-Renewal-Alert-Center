package Lab_58To60;

import java.util.*;
import java.io.*;

public class Main {

    // Write records into file
    static void writeFile(ArrayList<Student> list)
            throws IOException {

        FileWriter fw = new FileWriter("students.txt");

        for (Student s : list) {
            fw.write(s.toString() + "\n");
        }

        fw.close();

        System.out.println("Data written successfully");
    }

    // Read records from file
    static void readFile()
            throws IOException {

        BufferedReader br = new BufferedReader(
            new FileReader("students.txt")
        );

        String line;

        System.out.println("\nStudent Records:");

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }

    // Search student by ID
    static void searchStudent(ArrayList<Student> list, int id) {

        boolean found = false;

        for (Student s : list) {

            if (s.id == id) {
                System.out.println("Student Found: " + s);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found");
        }
    }

    // Update student marks
    static void updateStudent(ArrayList<Student> list, int id, int marks) {

        boolean found = false;

        for (Student s : list) {

            if (s.id == id) {

                s.marks = marks;
                found = true;

                System.out.println("Student updated successfully");
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found");
        }
    }

    public static void main(String[] args) {

        try {

            // Generics demonstration
            GenericBox<Integer> b1 = new GenericBox<>(100);
            GenericBox<String> b2 = new GenericBox<>("Java");

            System.out.println("Generics Example:");
            b1.display();
            b2.display();

            // Create ArrayList
            ArrayList<Student> list = new ArrayList<>();

            list.add(new Student(1, "Rahul", 85));
            list.add(new Student(2, "Aman", 70));
            list.add(new Student(3, "Priya", 90));

            // Write records
            writeFile(list);

            // Read records
            readFile();

            // Search student
            System.out.println("\nSearching Student:");

            searchStudent(list, 2);

            // Update student
            System.out.println("\nUpdating Student:");

            updateStudent(list, 2, 95);

            // Save updated records
            writeFile(list);

            // Display updated records
            System.out.println("\nUpdated File Records:");

            readFile();

        } catch (IOException e) {

            System.out.println("File Error: " + e.getMessage());
        }
    }
}
