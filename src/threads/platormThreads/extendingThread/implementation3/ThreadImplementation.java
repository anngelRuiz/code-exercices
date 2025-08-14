package threads.platormThreads.extendingThread.implementation3;

public class ThreadImplementation {

    public static void main(String[] args){
        Thread t = new Thread(() ->{
            System.out.println("This is a Thread");
            System.out.println("Thread ID: " + Thread.currentThread().getId());
            System.out.println("Thread Name: " + Thread.currentThread().getName());
        });
        t.start();
        t.start();
    }
}
