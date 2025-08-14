package designpatterns.creational.singleton;

public class LazyInitialization {

    private static volatile LazyInitialization instance;

    private LazyInitialization(){}

    public static LazyInitialization getInstance(){
        if(instance == null){
            synchronized (LazyInitialization.class){
                if(instance == null){
                    instance = new LazyInitialization();
                }
            }
        }
        return instance;
    }
}


// Double-checked looking with Lazy Initialization

/*
 Volatile variable to ensure visibility across threads
 Private constructor to prevent instantiation
 Public static method to provide access to the instance

    Double-check locking technique
        Check if instance is null
        Synchronize block
        Double-check locking
*/