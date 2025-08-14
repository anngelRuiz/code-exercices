package javaVersions.java8.methodReference;


import java.util.function.Consumer;

class Greeter{
    void greet(String name){
        System.out.println("Hello," + name);
    }
}

public class ReferenceInstancMethod {

    public static void main(String[] args) {
        Greeter greeter = new Greeter();
        Consumer<String> greeterFunction =  greeter::greet;
        greeterFunction.accept("Alice");
    }

}
