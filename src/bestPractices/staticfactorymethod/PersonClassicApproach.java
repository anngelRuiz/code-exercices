package bestPractices.staticfactorymethod;

import java.time.LocalDate;

public class PersonClassicApproach {

    private String name;
    private LocalDate birthday;

    PersonClassicApproach(String name, LocalDate birthday){
        this.name = name;
        this.birthday = birthday;
    }

    PersonClassicApproach(String name){
        this.name = name;
        this.birthday = LocalDate.now();
    }

}

// Note: Second constructor doesn't tell exatlcy what it does, comparing with a static facotry method that has name
