package tn.enis.subject;

import java.util.ArrayList;
import java.util.List;

import tn.enis.observer.Observer;

public class WeatherDate implements Subject {
	private List<Observer> observers = new ArrayList<>();
	private int temperature;
	private int pressure;
	private int humidity;

	@Override
	public void registerObserver(Observer observer) {
		observers.add(observer);
	}

	@Override
	public void removeObserver(Observer observer) {
		observers.remove(observer);
	}

	@Override
	public void notifyObservers() {
		observers.forEach(o -> o.update(temperature, pressure, humidity));

	}

	public void measurementChanged(int temperature, int pressure, int humidity) {
		this.temperature = temperature;
		this.pressure = pressure;
		this.humidity = humidity;

		notifyObservers();
	}

}
