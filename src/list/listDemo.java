package list;

import java.util.ArrayList;
import java.util.List;


public class listDemo {
    public static void main(String[] args) {
        List<String> users = new ArrayList<>();
        users.add("akshay");
        users.add("kajal");
        users.add("vishwa");

        System.out.println("All objects is here :-");

        for(String user : users){
            System.out.println(user);
        }

//        LIST OF OBJECTS
        Car car1 = new Car("Kia");
        Car car2 = new Car("thar");
        List<Car> carList = new ArrayList<>();
        carList.add(car1);
        carList.add(car2);

        System.out.println("All Cars is Here:- ");

        for(Car car : carList){
            System.out.println(car.brand);
        }



    }
}
