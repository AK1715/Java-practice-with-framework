package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FirstStreamDemo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9);

        // WithOut Stream Normal Loop Iteration 1
//        for(int number : numbers){
//            if(number % 2 == 0)
//                System.out.println(number);
//        }

        // With Stream Function Iteration 2
//        Stream<Integer> stream = numbers.stream()
//                .filter(n -> n % 2 ==0);
//        stream.forEach(System.out::println);

        // Using stream with filter and lambda function Iteration 3
//        Stream<Integer> stream = numbers.stream()
//                .filter(n -> n % 2 ==0);
//        List<Integer> stream1 = stream.toList();
//        stream1.forEach((item)-> System.out.print(item + ","));
//        System.out.println("this is also a list :- " + stream1);

        // Iteration 4
        List<Integer> stream = numbers.stream()
                .filter(n -> n % 2 ==0)
                .toList();
        System.out.println("this is also a list :- " + stream);

        // Using With Predicate Function Iteration 5
//        Stream<Integer> stream2 = numbers.stream();
//        Stream<Integer> stream3 = stream2.filter(p);
//        List<Integer> stream4 = stream3.toList();
//        System.out.println("this is a even number :- " + stream4);
    }

    static Predicate<Integer> p = new Predicate<Integer>() {
        @Override
        public boolean test(Integer ak) {
            int reminder = ak % 2;
            if (reminder == 0)
                return true;
            return false;
        }
    };

}
