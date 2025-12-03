package builtInFunction;

import java.util.function.BiConsumer;

public class BiConsumerDemo {
    public static void main(String[] args) {
        BiConsumer<Integer, Integer> addConsumer = (a,b) -> System.out.println("Addition of Two Number :- " + (a+b));
        addConsumer.accept(10,15);
    }
}
