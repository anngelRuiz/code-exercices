package javaVersions.java17.sealed;

sealed interface Driveable permits Vehicle{}

public sealed class Vehicle implements Driveable permits Car{}

sealed class Car extends Vehicle permits Ford, Volvo{}

final class Ford extends Car{}

final class Volvo extends Car{}

// prevents extends/inherence or implements

/*

Prevents classes extend or implement a particular class or interface

Sealed classes:
They provide a mechanism for controlling which classes can extend or implement a particular class or interface, allowing developers to define a restricted set of subclasses.
This feature enhances the predictability and maintainability of class hierarchies.
Also works with interfaces (we can define what classes implement the interface)

Making a class final prevents any class from inheriting from that class i.e the final class cannot become a super type at all
What i you wanted your class to be aviailable for inheritance but only to certains class

Final Classes: When a subclass is declared as final, it cannot be extended further.

This ensures that the class hierarchy remains predictable and prevents any unintended modifications or
extensions by other developers.

public sealed class Animal permits Dog, Cat {
    // Class implementation
}

public final class Dog extends Animal {
    // No further extension allowed
}

public sealed class Cat extends Animal permits PersianCat, SiameseCat {
    // Cat can have its own subclasses
}

public non-sealed class PersianCat extends Cat {
    // PersianCat can be extended by any other class
}
*/