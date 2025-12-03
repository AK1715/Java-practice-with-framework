package map;

import java.util.HashMap;
import java.util.Map;

public class mapDemo {
    public static void main(String[] args) {
        Map<Integer, String> users = new HashMap<>();
        users.put(1,"akshay");
        users.put(2,"kajal");
        users.put(3,"ak");
        users.put(4,"munni");
        users.put(5,"munni");

        System.out.println("All users is Here :- " + users.get(1));

        for(Map.Entry<Integer, String> user : users.entrySet()){
            System.out.println(user.getKey() + " : " + user.getValue());
        }
    }
}
