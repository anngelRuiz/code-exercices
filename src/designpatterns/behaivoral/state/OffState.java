package designpatterns.behaivoral.state;

public class OffState implements TVState{
    @Override
    public void turnOn() {
        System.out.println("Turning TV ON");
    }

    @Override
    public void turnOff() {
        System.out.println("TV is already OFF");
    }
}
