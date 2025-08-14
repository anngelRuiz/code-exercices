package designpatterns.behaivoral.state;

public class Main {
    public static void main(String[] args) {
        TVRemote remote = new TVRemote();
        remote.turnOn(); // Turning TV ON
        remote.turnOff(); // Turning TV OFF
        remote.turnOn(); // Turning TV ON
        remote.turnOn(); // Turning TV ON
    }
}
