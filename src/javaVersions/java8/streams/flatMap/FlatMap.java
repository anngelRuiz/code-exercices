package javaVersions.java8.streams.flatMap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMap {

    public static void main(String[] args){
        List<String> list = Arrays.asList("hello", "world", "java");
        System.out.println("Get all the Characters of a List[String] using FlatMap +");
        System.out.println("Input ->  " + list);
        List<Character> characterList = getCharacteres(list);
        System.out.println("Output -> " + characterList);
    }

    private static List<Character> getCharacteresOrg(List<String> list){
        return list.stream().flatMap(word -> word.chars().mapToObj( c -> (char) c)).collect(Collectors.toList());
    }

    private static List<Character> getCharacteres(List<String> list){
        return list.stream().flatMap(word -> word.chars().mapToObj(c -> (char) c)).toList();
    }

}



/*
flatMap():
Processing Collections: flatMap() is especially useful when you have a stream of elements, and each element contains a nested collection (e.g., a list), and you want to flatten those nested collections into a single stream.
Changing Data Types: You can also use flatMap() to change the data type of elements in a stream. For example, if you have a stream of objects, and each object has a list of something, you can flatten those lists and convert them into a new type of object.
*/