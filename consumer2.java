package streams.functionalinterfaces;

import java.util.function.Consumer;

public class consumer2 {
    public static void main(String[] args) {
        // A Consumer that prints a string
        Consumer<String> printer = s -> System.out.println("Hello, " + s);

        printer.accept("Archana");  // Output: Hello, Archana
    }
}
