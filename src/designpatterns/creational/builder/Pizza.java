package designpatterns.creational.builder;

import java.util.Arrays;

public class Pizza {
    private String crust;
    private String sauce;
    private String cheese;
    private String[] toppings;

    public Pizza(Builder builder){
        this.crust = builder.crust;
        this.sauce = builder.sauce;
        this.cheese = builder.cheese;
        this.toppings = builder.toppings;
    }

    public static class Builder {
        private String crust;
        private String sauce;
        private String cheese;
        private String[] toppings;

        // Mandatory parameters in constructor
//        public Builder(String crust) {
//            this.crust = crust;
//        }

        public Builder suace(String suace){
            this.sauce = suace;
            return this;
        }

        public Builder cheese(String cheese){
            this.cheese = cheese;
            return this;
        }

        public Builder toppings(String... toppings){
            this.toppings = toppings;
            return this;
        }

        public Pizza build(){
            return new Pizza(this);
        }
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "crust='" + crust + '\'' +
                ", sauce='" + sauce + '\'' +
                ", cheese='" + cheese + '\'' +
                ", toppings=" + Arrays.toString(toppings) +
                '}';
    }
}


