package Lab_10To11;

import java.util.TreeMap;

public class TreeMapDemo {

    public void performOperations() {

        TreeMap<Integer, String> map = new TreeMap<>();

        // Adding elements
        map.put(3, "Priya");
        map.put(1, "Rahul");
        map.put(2, "Aman");

        System.out.println("TreeMap: " + map);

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
