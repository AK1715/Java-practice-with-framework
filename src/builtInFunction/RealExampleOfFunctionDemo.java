package builtInFunction;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Predicate;

public class RealExampleOfFunctionDemo {
    public static void main(String[] args) {
        //<title> cost $ <price>
        // Function
        BiFunction<String, Double, String> formatter = (title , price) -> title + " Cost $ " + price;

        System.out.println(formatter.apply("Lover", 25.25));


        // Consumer
        BiConsumer<String, Double> formatterConsumer = (title,price) -> System.out.println(title + " Cost $ " + price);
        formatterConsumer.accept("AK",15.00);

//        // Predicate
        Predicate<Double> isExpensive = n -> n > 500;
        System.out.println(isExpensive.test(25.255554));
    }

}
