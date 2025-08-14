package javaVersions.java10;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class VarExcercice {

    public static void main(String[] args) {

        var number = 10; // inferred as int
        var name = "Alice"; // inferred as String

        var list = new ArrayList<String>(); // inferred as ArrayList<String>
        var stream = list.stream(); // inferred as Stream<String>

        enhanceForLoop();

    }


    private static void enhanceForLoop(){
        List<String> names = Arrays.asList("Angel", "Armando", "Alice");

        for(var name: names){
            System.out.println(name);
        }
    }

    private static void tryWithResources() throws IOException {
        try(var inputStream = new FileInputStream("file.txst")){
            // Use inputstream
        } // inferred as FileInputStream
    }
}
