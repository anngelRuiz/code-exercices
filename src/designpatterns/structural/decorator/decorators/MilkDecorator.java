package designpatterns.structural.decorator.decorators;

import designpatterns.structural.decorator.Coffee;
import designpatterns.structural.decorator.CoffeeDecorator;

public class MilkDecorator extends CoffeeDecorator {

    private double milkCost = 0.50;
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double cost() {
        return super.cost() + milkCost;
    }

    @Override
    public void ingredients() {
        coffee.ingredients();
        System.out.println("Adding milk");
    }
}