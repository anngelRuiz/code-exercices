package designpatterns.behaivoral.state;

public class OnState implements TVState{
    @Override
    public void turnOn() {
        System.out.println("TV is already ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Turning TV OFF");
    }
}
