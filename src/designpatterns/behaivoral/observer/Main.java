package designpatterns.behaivoral.observer;

public class Main {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();
        WeatherApp weatherApp = new WeatherApp();

        weatherStation.registerObserver(weatherApp);
        weatherStation.setMeasurements("Sunny");
    }
}
