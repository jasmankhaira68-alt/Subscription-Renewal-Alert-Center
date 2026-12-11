package Lab_10To11;


import java.util.TreeSet;

public class TreeSetDemo {

    public void performOperations() {

        TreeSet<Integer> set = new TreeSet<>();

        // Adding elements
        set.add(40);
        set.add(10);
        set.add(30);
        set.add(20);

        System.out.println("TreeSet: " + set);

        // Removing element
        set.remove(20);

        System.out.println("After removing: " + set);

        // Searching element
        if (set.contains(30)) {
            System.out.println("30 is found");
        } else {
            System.out.println("30 is not found");
        }

        // First and last element
        System.out.println("First element: " + set.first());
        System.out.println("Last element: " + set.last());
    }
}
