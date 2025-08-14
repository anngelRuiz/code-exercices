package designpatterns.structural.decorator.decorators;

import designpatterns.structural.decorator.Coffee;
import designpatterns.structural.decorator.CoffeeDecorator;

public class SugarDecorator extends CoffeeDecorator {

    private double sugarCost = 0.25;
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double cost() {
        return super.cost() + sugarCost;
    }

    @Override
    public void ingredients() {
        coffee.ingredients();
        System.out.println("Adding sugar");
    }
}