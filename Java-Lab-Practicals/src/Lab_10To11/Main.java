package Lab_10To11;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== HashSet Operations ===");
        HashSetDemo h = new HashSetDemo();
        h.performOperations();

        System.out.println("\n=== TreeSet Operations ===");
        TreeSetDemo t = new TreeSetDemo();
        t.performOperations();

        System.out.println("\n=== HashMap Operations ===");
        HashMapDemo hm = new HashMapDemo();
        hm.performOperations();

        System.out.println("\n=== TreeMap Operations ===");
        TreeMapDemo tm = new TreeMapDemo();
        tm.performOperations();
    }
}
