package builtInFunction;

import java.util.Arrays;
import java.util.List;

public class methodReferenceDemo {

    public static void main(String[] args) {
        // For loop
        List<String> names = Arrays.asList("Akshay", "kajal", "ak");
//        for (int i =0; i<names.size(); i++){
//            System.out.println(names.get(i));
//        }

        //using enhance for
//        for(String name : names){
//            System.out.println(name);
//        }

//        forEach function without lambda
//        names.forEach(new Consumer<String>() {
//            @Override
//            public void accept(String s) {
//                System.out.println(s);
//            }
//        });

        // forEach Loop with lambda function
//        names.forEach((String name) -> {
//                System.out.println(name);
//        });

//         forEach Loop without dataType
//        names.forEach(( name) -> {
//                System.out.println(name);
//        });

//        forEach withOut dataType and With lambda function
//        names.forEach(( name) -> System.out.println(name);

//        finally code function program
        names.forEach(System.out::println);

    }
}
