package javaVersions.java8.functionalnterface;

public class FunctionalInterfaceExample implements IMyFunctionInterface{

    public void myMethod(){
        System.out.println("implementation of Functional Interface");
    }

    public static void main(String[] args){
        FunctionalInterfaceExample fe = new FunctionalInterfaceExample();

        fe.myMethod();
    }
}
