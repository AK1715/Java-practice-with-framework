package Streams;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class DifferenceSourceDemo {
    // From Collection : e.g collection.stream().
    // From Array : e.g Arrays.stream().
    // From Specific : e.g Stream.of("a","b","c").
    // From Function : e.g Stream.iterate(0, n -> n + 2).
    // From File :  e.g Files.lines(path).
    // From Stream : e.g Stream.empty().
    public static void main(String[] args) {

        // Collection  stream
//        List<Integer> number = Arrays.asList(1,2,3,4,5,6,7,8,9);
//        Stream<Integer> stream = number.stream();
//        stream.forEach(System.out::println);

        // Array stream
//        int[] number = {2,4,6,8,10};
//        IntStream streamArray = Arrays.stream(number);
//        streamArray.forEach(System.out::println);

        // specific stream
//        Stream<String> stringStream = Stream.of("a", "b", "c");
//        stringStream.forEach(System.out::println);

        // Function stream (iterate)
//        Stream<Integer> stream1 = Stream.iterate(0, n -> n + 2);
//        stream1.forEach(System.out::println);

        // file stream
//        Stream<String> fileStream = null;
//        try {
//            fileStream = Files.lines(Path.of("path"));
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        fileStream.forEach(System.out::println);


        // empty Stream
//        Stream<String> emptyStream = Stream.empty();


    }
}
