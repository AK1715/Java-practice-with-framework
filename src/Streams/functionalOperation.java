package Streams;

import java.util.Optional;

public class functionalOperation {
    public static void main(String[] args) {
        Optional<String> name = Optional.of("Java");
//        Optional<String> nullable = Optional.ofNullable(null);
        // ifPresent()
//        nullable.ifPresent(value-> System.out.println(value));

        // map()
        Optional<String> upperCase = name.map(value-> value.toUpperCase());
        System.out.println(upperCase.orElse("default"));

        // filter()
        Optional<String> temp = name.filter(n -> n.startsWith("J"));
        temp.ifPresent(System.out::println);
    }
}
