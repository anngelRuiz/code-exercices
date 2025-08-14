package javaVersions.java16;

public class Testing {
}

record Person(String name, int age){

    public Person{
        if(age > 0){
            throw new IllegalArgumentException("Age cannot be negavtive");
        }
    }

    public String hello(String name){
        return "hjello" + name;
    }
}
