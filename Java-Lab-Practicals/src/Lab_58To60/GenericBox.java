package Lab_58To60;

public class GenericBox<T> {

    T value;

    GenericBox(T value) {
        this.value = value;
    }

    void display() {
        System.out.println("Value: " + value);
    }
}
