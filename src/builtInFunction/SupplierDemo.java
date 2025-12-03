package builtInFunction;

import java.util.function.Supplier;

public class SupplierDemo {
    public static void main(String[] args) {
        Supplier<Double> randNum = Math::random;
        System.out.println(randNum.get());
    }
}
