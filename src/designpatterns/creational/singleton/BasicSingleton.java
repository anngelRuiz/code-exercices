package designpatterns.creational.singleton;

public class BasicSingleton {

    private static final BasicSingleton INSTANCE = new BasicSingleton();

    private BasicSingleton(){}

    public static BasicSingleton getInstance(){
        return INSTANCE;
    }

}

/*
    Eagerly create the single instance
    Private constructor to prevent instantiation
    Public method to provide access to the instance
*/
