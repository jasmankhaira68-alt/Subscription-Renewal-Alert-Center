package Lab_8To9;


import java.util.LinkedList;

public class LinkedListDemo {

    public void performOperations() {

        LinkedList<String> fruits = new LinkedList<>();

        // Adding elements
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("Orange");

        System.out.println("LinkedList: " + fruits);

        // Adding element at first position
        fruits.addFirst("Grapes");

        System.out.println("After adding: " + fruits);

        // Removing an element
        fruits.remove("Mango");

        System.out.println("After removing: " + fruits);

        // Displaying elements
        System.out.println("Final LinkedList: " + fruits);
    }
}

