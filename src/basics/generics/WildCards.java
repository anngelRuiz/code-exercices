package basics.generics;

public class WildCards {
}

/*
3. Wildcards in Generics
Wildcards are represented by the question mark (?) and are used to denote an unknown type.
Upper Bounded Wildcards: Restrict the unknown type to be a specific type or a subtype.
Example:
java
public static void processNumbers(List<? extends Number> list) {
    for (Number number : list) {
        System.out.println(number);
    }
}

Lower Bounded Wildcards: Restrict the unknown type to be a specific type or a supertype.
Example:
java
public static void addNumbers(List<? super Integer> list) {
    list.add(10); // Can add Integer or its subclasses
}

Unbounded Wildcards: Used when you don’t know what the actual type will be.
Example:
java
public static void printList(List<?> list) {
    for (Object element : list) {
        System.out.println(element);
    }
}

Advantages of Using Generics
Compile-Time Type Checking: Errors related to types are caught at compile time rather than at runtime.
Increased Code Reusability: Write methods and classes that can handle various data types without duplicating code.
Cleaner Code: Reduces the need for explicit casting and makes code easier to read and maintain.
Conclusion
Generics are a fundamental feature in Java that enhances the language's ability to handle different data types while maintaining type safety and code reusability. By using generics, developers can write more flexible and maintainable code, particularly when working with collections and data structures.
*/
