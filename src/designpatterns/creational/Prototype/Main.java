package designpatterns.creational.Prototype;

public class Main {

    public static void main(String[] args) {
        Employee employee1 = new Employee(1, "Angel", 29);
        Employee employee2 = (Employee) employee1.clone();

        System.out.println(employee1);
        System.out.println(employee2);

    }

}
