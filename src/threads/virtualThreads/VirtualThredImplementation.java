package threads.virtualThreads;

public class VirtualThredImplementation {

    public static void main(String[] args) throws InterruptedException {
        vtWithName();
    }

    public static void helloWorld() throws InterruptedException {
        //Thread t = Thread.startVirtualThread(() -> System.out.println("Hello world"));
        //t.join();
    }

    public static void vtWithName() throws InterruptedException {
        //Thread.Builder builder = Thread.virtual().name("Virtual Thread");
        //Runnable task = () -> System.out.println("Hello world");
        //Thread t = builder.start(task);
        //System.out.println(t.getName());
        //t.join();
    }

}
