package Lab_39To49;

import java.util.ArrayList;
import java.util.Scanner;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        try {
            dao.createTable();

            int choice;

            do {
                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Insert Student");
                System.out.println("2. Display Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Show Metadata");
                System.out.println("0. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                try {

                    switch (choice) {

                        case 1:
                            System.out.print("Enter ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Age: ");
                            int age = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Course: ");
                            String course = sc.nextLine();

                            Student s = new Student(id, name, age, course);

                            dao.insertStudent(s);
                            break;

                        case 2:
                            ArrayList<Student> list = dao.getStudents();

                            System.out.println("\nID  Name  Age  Course");

                            for (Student st : list) {
                                st.display();
                            }
                            break;

                        case 3:
                            System.out.print("Enter Student ID: ");
                            int updateId = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter New Name: ");
                            String newName = sc.nextLine();

                            dao.updateStudent(updateId, newName);
                            break;

                        case 4:
                            System.out.print("Enter Student ID: ");
                            int deleteId = sc.nextInt();

                            dao.deleteStudent(deleteId);
                            break;

                        case 5:
                            dao.showMetadata();
                            break;

                        case 0:
                            System.out.println("Exiting program...");
                            break;

                        default:
                            System.out.println("Invalid choice");
                    }

                } catch (SQLException e) {
                    System.out.println("Database Error: " + e.getMessage());
                }

            } while (choice != 0);

        } catch (SQLException e) {
            System.out.println("Connection Error: " + e.getMessage());
        }

        sc.close();
    }
}
