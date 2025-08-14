package designpatterns.structural.decorator;

import designpatterns.structural.decorator.decorators.MilkDecorator;
import designpatterns.structural.decorator.decorators.SugarDecorator;

public class Main {
    public static void main(String[] args) {
        Coffee coffee = new SimpleCoffee();
        Coffee coffeeWithMilk = new MilkDecorator(coffee);
        Coffee coffeeWithMilkAndSugar = new SugarDecorator(coffeeWithMilk);

        System.out.println("Simple Coffee:");
        System.out.println("Cost: $" + coffee.cost());
        coffee.ingredients();

        System.out.println("\nCoffee with Milk:");
        System.out.println("Cost: $" + coffeeWithMilk.cost());
        coffeeWithMilk.ingredients();

        System.out.println("\nCoffee with Milk and Sugar:");
        System.out.println("Total Cost: $" + coffeeWithMilkAndSugar.cost());
        coffeeWithMilkAndSugar.ingredients();
    }
}


/*
Decorator is a structural deisng pattern that helps you to add new behavior to objects without modifing the conrect object,
basiccaly you are going to have an interface that is implemented by your concret object and your decorator/wrapper class,
then you are going to create Decorator classes and in this classes you are goind to add new behavour,
The resulting object (decorated object) has the same interface as the original but with additional functionalities.


The Decorator design pattern is a structural pattern that allows you to dynamically add new behaviors to objects without altering their original structure.
It involves creating a decorator class that implements the same interface as the concrete object and wraps it to add new functionalities.
This pattern enables you to extend an object's behavior at runtime by stacking multiple decorators, each adding a specific feature, while maintaining the original object's interface
* */