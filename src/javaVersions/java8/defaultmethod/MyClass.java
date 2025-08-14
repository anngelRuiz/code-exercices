package javaVersions.java8.defaultmethod;

public class MyClass implements MyInterface, NewInter{

    @Override
    public void defaultMethod(){
        System.out.println("Overrided default method");
    }

}
