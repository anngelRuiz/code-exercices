package javaVersions.java8.defaultmethod;

public interface MyInterface {

    default void defaultMethod(){
        System.out.println("Using default method");
    }
}


// You can override the default method in the class that implement the Interface