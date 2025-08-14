package designpatterns.structural.decorator;

public class SimpleCoffee implements Coffee {

    private double cost = 1.0;
    @Override
    public double cost() {
        //System.out.println("Cost: $1");
        return cost;
    }

    @Override
    public void ingredients() {
        System.out.println("Ingredients: Coffee");
    }
}