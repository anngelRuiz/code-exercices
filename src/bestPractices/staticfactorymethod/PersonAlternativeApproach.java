package bestPractices.staticfactorymethod;

import java.time.LocalDate;

public class PersonAlternativeApproach {

    private String name;
    private LocalDate birthday;

    PersonAlternativeApproach(String name, LocalDate birthday){
        this.name = name;
        this.birthday = birthday;
    }

    static PersonAlternativeApproach of(String name, LocalDate birthday){
        return new PersonAlternativeApproach(name, birthday);
    }

    static PersonAlternativeApproach getNewBorn(String name){
        return new PersonAlternativeApproach(name, LocalDate.now());
    }

}

// Notes:
// Great alternative to consturctors
// Allow custom names
// Allow caching
// Allow returning subtypes