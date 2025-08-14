package threads.platormThreads.extendingThread.implementation2;

public class MultiThreading {

    public static void main(String[] args){
        MultiThreadingThing myThing = new MultiThreadingThing();
        myThing.start();
    }

}

/*

myThing.run();
It will run the code, but it wont do it in seperate thread, use myThing.start()

myThing.start()
myThing.run();

 */