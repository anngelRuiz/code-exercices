package javaVersions.java21;

import java.lang.Thread;
import java.util.concurrent.ThreadFactory;

public class VirtualThreads {

    public static void main(String[] args){

    }

    public static void UsingThreadStartVirtualThread1(){
        Runnable runnable = () -> System.out.println("Inside runnable");

        Thread vThread = Thread.startVirtualThread(runnable);

        vThread.start();
    }

    public static void UsingThreadStartVirtualThread2(){
        Thread vThread = Thread.startVirtualThread(() -> {
            System.out.println("Inside Runnable");
        });

        vThread.start();
    }

    public static void UsingThreadBuilder1(){
        Runnable runnable = () -> System.out.println("Inside runnable");

        Thread vThread = Thread.ofVirtual().start(runnable);
    }

    public static void UsingThreadBuilder2(){
        Runnable runnable = () -> System.out.println("Inside runnable");
        Thread.Builder builder = Thread.ofVirtual().name("JVM-Thread");

        Thread t1 = builder.start(runnable);
        Thread t2 = builder.start(runnable);
    }




}

//https://howtodoinjava.com/java/multi-threading/virtual-threads/