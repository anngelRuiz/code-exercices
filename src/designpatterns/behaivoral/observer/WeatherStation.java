package designpatterns.behaivoral.observer;

import java.util.ArrayList;
import java.util.List;

// Concrete Subject
public class WeatherStation implements Subject {
    private List<Observer> observers;

    public WeatherStation() {
        this.observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    public void setMeasurements(String message) {
        notifyObservers(message);
    }
}