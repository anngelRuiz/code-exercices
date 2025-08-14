package javaVersions.java16.records;

public record RecordPerson(String name, int age) {


    public RecordPerson{
        if(age < 0){
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }

    public String hello(String name){
        return "Hello " + name;
    }

}

record Person(String name, int age){

    public Person{
        if(age < 0){
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }
}

/*
Record initializes the components and automatically generates:
private final field for each component.
constructor
getters
equals()
hashCode()
toString()

Records cannot extend other classes (they implicitly extend java.lang.Record).
Records are implicitly final and cannot be abstract.
Java 16 became standard
*/
