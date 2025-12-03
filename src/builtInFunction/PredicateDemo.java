package builtInFunction;

import java.util.function.BiPredicate;

public class PredicateDemo {
    public static void main(String[] args) {
//        Predicate<Integer> isEven = n -> n % 2 ==0;
//        System.out.println(isEven.test(10));

        BiPredicate<Integer, Integer> isSumEven = (a, b) -> (a +b) % 2 == 0;
        System.out.println(isSumEven.test(2,2));
    }
}
