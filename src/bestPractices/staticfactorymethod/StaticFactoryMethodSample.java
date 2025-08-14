package bestPractices.staticfactorymethod;

import java.time.LocalDate;

public class StaticFactoryMethodSample {

    public static void main(String[] args){
        System.out.println("-- CLASSIS APPROACH --");
        showClassicApproach();

        System.out.println("-- ALTERNATIVE APPROACH --");
    }

    private static void showClassicApproach(){
        PersonClassicApproach personClassicApproach = new PersonClassicApproach("Jhon", LocalDate.of(1992, 10, 15));
    }

    private static void showAlternativeApproach(){
        PersonAlternativeApproach personAlternativeApproach = PersonAlternativeApproach.of("Jhon", LocalDate.of(1992, 10, 15));
    }
}
