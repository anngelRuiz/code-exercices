package javaVersions.java8.optional.basics;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class BasicsOptional {

    public static void main(String[] args){

    }

    public static void creatingOptional(){
        // Create an empty Optional
        Optional<String> emptyOptional = Optional.empty();

        // Create an Optional iwth a non-null value
        Optional<String> optionalWithValue = Optional.of("hello");

        // Creating an Optional that may or may not have a value (nullable)
        Optional<String> nullableOptional = Optional.ofNullable(null);
    }

    private static void isPresent(){
        Optional<String> nonNullOptional = Optional.of("Hello is Present");

        if(nonNullOptional.isPresent()){
            System.out.println(nonNullOptional.get());
        }
    }

    private static void ifPresent(){
        List<String> values = Arrays.asList("Hello if Present", "Hello2 if Present2");
        Optional<List<String>> nonNullOptional = Optional.of(values);

        nonNullOptional.ifPresent(list -> {
            list.forEach(System.out::println);
        });
    }

    public static void accessingValues(){
        Optional<String> optional = Optional.of("hello");
        // Get the value if present, otherwise throw NoSuchElement
        String value = optional.get();

        // CHeck if a value is present
        if(optional.isPresent()){
            // Add you logic
            String val = optional.get();
        }

        // Retrieve the value, or a default value if not present
        String result = optional.orElse("Defaut value");
        String valueOrDefaultFromSupplier = optional.orElseGet(() -> "generateDefaultValue()");

        // Retrieve the vlaue, or throw a specified exception if not present
        String resultt = optional.orElseThrow(() -> new NoSuchElementException("No value present"));
        String valueOrThrow = optional.orElseThrow(() -> new IllegalArgumentException("Value is absent"));

    }

    public static void transformationOptional(){
        //TransformationOptional
        //Handling Values using Functional Approach
        Optional<String> optional = Optional.of("hello");

        // If the value is present, apply the provided Optional-bearing mapping function
        Optional<Integer> lengthOptional = optional.map(String::length);
        lengthOptional.ifPresent(System.out::println);

        Optional<String> upperCaseOptional = optional.flatMap(str -> Optional.of(str.toUpperCase()));

        optional.ifPresent(val -> System.out.println("Value is present:" + val));
    }

    public static void avoidingNullPointerException(){
        String value = null;

        // Without Optional
        String result = (value!= null) ? value: "Default";

        // Instead of:
        //String str = value.toUpperCase(); // Throws NullPointerException

        // With Optional
        String resultFromOptional = Optional.ofNullable(value).orElse("Defualt");
    }

}
