package javaVersions.java21;

public class testing {

    public static void usingThreadStartVirtualThread(){
        Runnable runnable = () -> System.out.println("Runnable");

        Thread t1 = Thread.startVirtualThread(runnable);

        t1.start();
    }

    public static void UsingThreadStartVirtualThread2(){
        Thread t1 = Thread.startVirtualThread(() -> {
            System.out.println("Runnable");
        });

        t1.start();
    }
    public static void UsingThreadBuilder1(){
        Runnable runnable = () -> System.out.println("runnalbe");
        Thread.Builder builder = Thread.ofVirtual().name("asdfa");

        Thread t1 = builder.start(runnable);
        Thread t2 = builder.start(runnable);
    }
}
