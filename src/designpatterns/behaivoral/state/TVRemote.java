package designpatterns.behaivoral.state;

public class TVRemote {
    private TVState state;

    public TVRemote() {
        this.state = new OffState();
    }

    public void setState(TVState state) {
        this.state = state;
    }

    public void turnOn() {
        state.turnOn();
        setState(new OnState()); // Transition to ON state
    }

    public void turnOff() {
        state.turnOff();
        setState(new OffState()); // Transition to OFF state
    }
}
