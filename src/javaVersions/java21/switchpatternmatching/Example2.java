package javaVersions.java21.switchpatternmatching;

public class Example2 {

    public static void main(String[] args) {
        basicLogic();
        guardedPatterns();
        recordPatterns();
    }

    private static void basicLogic(){
        Object obj = "I'm String";
        //Object obj = 7;
        //Object obj = null;


        switch (obj){
            case String s -> System.out.println("It's a String: " + s);
            case Integer i when i > 5 -> System.out.println("It's greater then 5: Number: " + i);
            case Integer i -> System.out.println("It's a Integer: " + i);
            case null -> System.out.println("It's a null object");
            default -> System.out.println("Unkown type");
        }
    }

    private static void guardedPatterns(){
        Object obj = -7;

        switch (obj){
            case Integer i when i > 0 -> System.out.println("Positive number: " + i);
            case Integer i when i < 0 -> System.out.println("Negative number: " + i);
            case null -> System.out.println("It's a null object");
            default -> System.out.println("Not an integer");
        }
    }

    private static void recordPatterns(){
        Object shape = new Circle(2.0);
        //Object shape = new Rectangle(2.0, 4.0);

        String result = switch (shape) {
            case Circle(double radius) -> "Circle with radius: " + radius;
            case Rectangle(double width, double height) -> "Rectangle with width: " + width + ", height: " + height;
            case null -> "Received null";a
            default -> "Uknown shape";
        };

        System.out.println(result);
    }

    record Circle(double radius){}
    record Rectangle(double width, double height){}
}
