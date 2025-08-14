package javaVersions.java8.todelete;

import javax.swing.text.html.Option;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class ToDelete {

    public static void main(String[] args) {

        Predicate<String> predicate = s -> s.length() < 5;

        System.out.println(predicate.test("programming"));
    }

}