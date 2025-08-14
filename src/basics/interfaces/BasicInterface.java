package basics.interfaces;

public interface BasicInterface {

    void abstractMethod();

    default void defaultMethod(){
        System.out.println("This is a default method from MyInterface");
        privateMethod();
    }

    static int add(int a, int b){
        return a + b;
    }

    private void privateMethod(){
        System.out.println("Calling my private method that it contains myinterface");
    }

    private static void staticPrivateMethod(){
        System.out.println("Private static method");
    }

    int CONSTANT_VALUE = 23;
}


/*
Default Methods
Static Methods
Private Methods
Private Static Methods
Functional Interfaces
Constants
*/