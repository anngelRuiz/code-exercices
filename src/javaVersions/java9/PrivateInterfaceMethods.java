package javaVersions.java9;

/*
Two  advantages:
    Reduce code duplication
    Improve code encapsulation
 */

interface InefficientTennis{ // Lots of code duplication
   static void forehand(){
       System.out.println("Move into position");
       System.out.println("Hitting a forehand");
       System.out.println("Move bavck into ready position");
   }

    static void backhand(){
        System.out.println("Move into position");
        System.out.println("Hitting a backhand");
        System.out.println("Move bavck into ready position");
    }

    static void smash(){
        System.out.println("Move into position");
        System.out.println("Hitting a smash");
        System.out.println("Move bavck into ready position");
    }
}

interface Tennis{
    private static void hit(String stroke){
        System.out.println("Move into position");
        System.out.println("Hitting a" + stroke);
        System.out.println("Move bavck into ready position");
    }

    static void forehand(){hit("forehand");} // from a static method -ok
    default void backhand(){hit("backhand");} // from a default method - ok
    private void smash(){hit("smash");} // from another private method - ok
}

class ProfessionalTennis implements Tennis{}

public class PrivateInterfaceMethods {
    public static void main(String[] args){
        Tennis tennis = new ProfessionalTennis();
        tennis.backhand();
        Tennis.forehand();
    }
}

/*
Two  advantages:
Reduce code duplication
Improve code encapsulation

Introduce in Java 9, interface can no have private methods
These private methods can be both static and non-static
As they are private, they are accessible within the interface only
As with classes, you cannot access a non-static interface method from a static method
*/

