package Lab_10To11;


import java.util.HashSet;

public class HashSetDemo {

    public void performOperations() {

        HashSet<String> set = new HashSet<>();

        // Adding elements
        set.add("Apple");
        set.add("Mango");
        set.add("Banana");
        set.add("Apple");

        System.out.println("HashSet: " + set);

        // Removing element
        set.remove("Mango");

        System.out.println("After removing: " + set);

        // Searching element
        if (set.contains("Apple")) {
            System.out.println("Apple is found");
        } else {
            System.out.println("Apple is not found");
        }
    }
}
