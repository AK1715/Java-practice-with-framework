package lambda;


public class LambdaDemo {
    public static void main(String[] args) {

        // InterFace Without Parameters
////        STEP WAY 1
//        bookAction action1 = new bookAction() {
//            @Override
//            public void perform() {
//                System.out.println("Action Performed");
//            }
//        };
//
////        STEP WAY 2
//        bookAction action2 = () -> {
//            System.out.println("Action Performed");
//        };
//        action2.perform();
//
//        // STEP WAY 3
//        bookAction action3 = () -> System.out.println("Action Performed");
//        action3.perform();


        // Interface With Parameters
//        Operation add1 = (a,b) -> a + b;
//        System.out.println(add1.add(2 ,2));

//        Operation add2 = (int a, int b) -> {
//                return a+b;
//            };
//        System.out.println(add2.add(10,15));


        //thread interface
//        new Thread(() -> System.out.println("New Thread is Created")).start();
    }
}
