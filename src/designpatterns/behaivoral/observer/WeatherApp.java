package designpatterns.behaivoral.observer;

// Concrete Observer
public class WeatherApp implements Observer {
    @Override
    public void update(String message) {
        System.out.println("Weather App received update: " + message);
    }
}