package javaVersions.java21.switchpatternmatching;

enum ShapeType { CIRCLE, RECTANGLE, TRIANGLE }

abstract class Shape {
    public ShapeType type;
}

class Circle extends Shape {
    public double radius;

    public Circle() {
        this.type = ShapeType.CIRCLE;
    }

}

class Rectangle extends Shape {
    public double width, height;

    public Rectangle() {
        this.type = ShapeType.RECTANGLE;
    }

}

class Triangle extends Shape {
    public double base, height;

    public Triangle() {
        this.type = ShapeType.TRIANGLE;
    }

}

public class PatternMatchingSwitch {

    public static void main(String[] arg){

    }

    // Using PatternMatchingForSwitch
    public double calculateArea(Shape shape){

        return switch( shape ){
            case Circle c -> Math.PI * c.radius * c.radius;
            case Rectangle r -> r.width * r.height;
            case Triangle t -> 0.5 * t.base * t.height;
            default -> throw new IllegalArgumentException("Unkown shape");
        };
    }



    // Pre PatternMatchingSwitch
    public double calculateArea2(Shape shape) {
        switch (shape.type) {
            case CIRCLE:
                Circle c = (Circle) shape;
                return Math.PI * c.radius * c.radius;
            case RECTANGLE:
                Rectangle r = (Rectangle) shape;
                return r.width * r.height;
            case TRIANGLE:
                Triangle t = (Triangle) shape;
                return 0.5 * t.base * t.height;
            default:
                throw new IllegalArgumentException("Unknown shape type!");
        }
    }
}
//https://blog.payara.fish/switching-up-java-unpacking-pattern-matching-in-java-21

