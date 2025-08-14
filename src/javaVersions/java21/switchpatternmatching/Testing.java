package javaVersions.java21.switchpatternmatching;

public class Testing {

    public static void main(String[] args) {
        basicLogic();
    }

    private static void basicLogic(){
        //Object obj = "I'm string";
        Object obj = 6;
        //Object obj = null;

        switch (obj){
            case String s-> System.out.println("Its a string: " + s);
            case Integer i when i > 5 -> System.out.println("It's greater then 5: Number: " + i);
            case Integer i -> System.out.println("Im a integer: " + i);
            case null -> System.out.println("Its null");


            default -> System.out.println("unkown type");
        }
    }

}
