package Streams;

import java.util.Optional;

public class NPEDemo {
    public static void main(String[] args) {
        String name = "java";

        Optional<String> optionalString = Optional.of("java");
        System.out.println(optionalString);

        Optional<String> empty = Optional.empty();
        System.out.println(empty);

        Optional<String> mayBe = Optional.ofNullable(null);
        System.out.println(mayBe);

        // Checking Values
//        System.out.println(optionalString.isPresent());
//        System.out.println(empty.isPresent());
//        System.out.println(mayBe.isPresent());

        // isEmpty
//        System.out.println(optionalString.isEmpty());
//        System.out.println(empty.isEmpty());
//        System.out.println(mayBe.isEmpty());

        // get
//        System.out.println(optionalString.get());
//        System.out.println(mayBe.get());

        // orElse()
//        System.out.println(optionalString.orElse("default"));

        // orElseGet()
//        System.out.println(mayBe.orElseGet(() -> {
//            System.out.println("Generating Default Value");
//            return "default";
//        }));

        // orElseThrow()
        String newResult = mayBe.orElseThrow(
                () -> new RuntimeException("Not Found")
        );
        System.out.println(newResult);


    }
}
