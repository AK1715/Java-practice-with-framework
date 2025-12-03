package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class SteamsDemo {
    public static void main(String[] args) {


        List<String> items = Arrays.asList("apple", "mango", "pineApple");

        // without Stream Function
//        for (String fruit : items){
//            System.out.println(fruit);
//        }

//        // Steam With lambda Function
//        Stream<String> stream = items.stream();
//        stream.forEach((item)-> System.out.println(item));

        // Stream with method Reference
        Stream<String> stream1 = items.stream()
                .filter(name -> name.startsWith("a"));
        stream1.forEach(System.out::println);

    }
}
