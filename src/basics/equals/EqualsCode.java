package basics.equals;

public class EqualsCode {

    public static void main(String[] args) {
        Person person1 = new Person("Alice");
        Person person2 = new Person("Alice");

        if(person1 == person2){
            System.out.println("Both references point to the same object");
        }else{
            System.out.println("Different object in memory");
        }

        if(person1.equals(person2)){
            System.out.println("Both persons are equal");
        }else{
            System.out.println("Persons are not equal");
        }
    }
}
