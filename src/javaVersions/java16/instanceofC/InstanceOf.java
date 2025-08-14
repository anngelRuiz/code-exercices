package javaVersions.java16.instanceofC;

record Book(String title, String author, int year) {}

public class InstanceOf {

    public static void main(String[] args) {
        Book book = new Book("My code", "Angel V.", 2044);
        priorToJava16(book);
        asOfJava16(book);
    }

    private static void priorToJava16(Object obj){
        if(obj instanceof Book){  // Redundant casting
            Book book = (Book) obj;
            // use book
        }
    }

    static void asOfJava16(Object obj){
        // As of Java 16
        if(obj instanceof Book b){
            System.out.println(b.title());
            System.out.println(b.author());
            System.out.println(b.year());
        }

        // As of Java 21
        if (obj instanceof Book(String title, String author, int year)) {
            System.out.println(year);
        }
    }

    static void testing(Object obj){
        //prior to java 16
        if(obj instanceof Book b){
            Book book = (Book) obj;
            // using book
        }

        //as of java 16
        if(obj instanceof Book b){
            System.out.println(b.title());
            ///
            ///
        }

        if(obj instanceof Book(String title, String author, int year)){
            System.out.println(title);
        }
    }
}

//https://www.linkedin.com/pulse/every-java-21-developer-must-propose-record-patterns-python-uv7hc/
