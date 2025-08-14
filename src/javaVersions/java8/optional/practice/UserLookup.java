package javaVersions.java8.optional.practice;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

class User {
    private String name;

    public User(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
}

public class UserLookup {

    private static Map<Integer, User> userDatabase = new HashMap<>();

    static {
        userDatabase.put(1, new User("Alice"));
        userDatabase.put(2, new User("Bob"));
    }

    public static Optional<User> findUserById(int id){
        return Optional.ofNullable(userDatabase.get(id));
    }

    public static User findUserById2(int id){
        return Optional.ofNullable(userDatabase.get(id)).orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + id));
    }

    public static void main(String[] args) {
        Optional<User> user = findUserById(1);
        user.ifPresent( u -> System.out.println("User found: " + u.getName()));


        Optional<User> missingUser = findUserById(3);
        missingUser.ifPresent(u -> System.out.println("User found: " + u.getName()));


        try{
            User user2 = findUserById2(3); // This will throw an exception
            System.out.println(user2.getName());
        }catch (IllegalArgumentException e){
            System.err.println(e.getMessage());
        }

        User existingUser = findUserById2(1);
        System.out.println(existingUser.getName());
    }
}
