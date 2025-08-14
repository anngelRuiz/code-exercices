package designpatterns.structural.proxy;

public class Main {

    public static void main(String[] args) {
        Image image1 = new ProxyImage("HiRes_10MB_Photo1");
        Image image2 = new ProxyImage("HiRes_10MB_Photo2");

        System.out.println("Image1");
        image1.display(); // Loading happens here

        System.out.println("\nImage2");
        image2.display(); // Loading happens here

        System.out.println("\nImage1 again");
        image1.display(); // No loading this time
    }

}

/*
The Proxy design pattern is a structural design pattern that provides a surrogate or placeholder for another object to control access to it.
A proxy acts as an intermediary between the client and the real object, implementing the same interface as the real object.
This allows the proxy to add additional functionality, such as caching, lazy loading, access control, or logging, without modifying the original object
* */
