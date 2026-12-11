package Lab_10To11;

import java.util.HashMap;

public class HashMapDemo {

    public void performOperations() {

        HashMap<Integer, String> map = new HashMap<>();

        // Adding elements
        map.put(1, "Rahul");
        map.put(2, "Aman");
        map.put(3, "Priya");

        System.out.println("HashMap: " + map);

        // Removing element
        map.remove(2);

        System.out.println("After removing: " + map);

        // Searching key
        if (map.containsKey(1)) {
            System.out.println("Key 1 is found");
        } else {
            System.out.println("Key 1 is not found");
        }

        // Accessing value
        System.out.println("Student name: " + map.get(1));
    }
}
