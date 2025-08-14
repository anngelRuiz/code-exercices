package javaVersions.java8.defaultmethod;

public class DefaultMethod {

    public static void main(String[] args){
        MyClass myClass = new MyClass();

        myClass.defaultMethod();

        System.out.println(myClass.sum());
    }

}
