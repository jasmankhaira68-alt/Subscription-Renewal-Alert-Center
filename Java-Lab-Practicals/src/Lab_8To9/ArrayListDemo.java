package Lab_8To9;


import java.util.ArrayList;

public class ArrayListDemo {

    public void performOperations() {

        ArrayList<String> names = new ArrayList<>();

        // Adding elements
        names.add("Rahul");
        names.add("Aman");
        names.add("Priya");
        names.add("Karan");

        System.out.println("ArrayList: " + names);

        // Removing an element
        names.remove("Aman");

        System.out.println("After removing: " + names);

        // Searching an element
        if (names.contains("Priya")) {
            System.out.println("Priya is found");
        } else {
            System.out.println("Priya is not found");
        }
    }
}
