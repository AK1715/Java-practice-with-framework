package Streams.Terminal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class terminalOperationDemo {
    public static void main(String[] args) {
        // reduce()
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 21);

//        Stream<Integer> stream = numbers.stream();
//        int sum1 = stream.reduce(0, (num, sum) -> num + sum);
//        System.out.println("sum " + sum1);

//        int total = numbers.stream()
//                .reduce(0, (acc, num) -> acc + num);
//        System.out.println("Total"+total);

        // collect()
//        List<Integer> collect = numbers.stream()
//                .filter(n -> n % 2 ==0)
//                .toList();
//        System.out.println(collect);

//        Set<Integer> collect1 = numbers.stream()
//                .filter(n -> n % 2 ==0)
//                .collect(Collectors.toSet());
//        System.out.println(collect1);


        // find & match
//        System.out.println(numbers.stream().findFirst().get());
//        System.out.println(numbers.stream().findAny().get());

//        boolean bool = numbers.stream()
//                .anyMatch(n -> n == 40);
//        System.out.println(bool);


        // iteration
//        numbers.stream()
//                .forEach(System.out::println);

    }
}
