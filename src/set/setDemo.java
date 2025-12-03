package set;

import java.util.HashSet;
import java.util.Set;

public class setDemo {
    public static void main(String[] args) {
        Set<String> users = new HashSet<>();
        users.add("akshay");
        users.add("kajal");
        users.add("akshay");
        users.add("ak");

        System.out.println("All users is Here :- ");
        for(String user : users){
            System.out.println(user);
        }
    }
}
