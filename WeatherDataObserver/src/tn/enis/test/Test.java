package tn.enis.test;

import tn.enis.observer.CurrentConditionsDisplay;
import tn.enis.observer.ForecastDisplay;
import tn.enis.observer.StatisticsDisplay;
import tn.enis.subject.WeatherDate;

public class Test {
	public static void main(String[] args) {
		WeatherDate wd = new WeatherDate();

		CurrentConditionsDisplay ccd = new CurrentConditionsDisplay();
		ForecastDisplay fd = new ForecastDisplay();
		StatisticsDisplay sd = new StatisticsDisplay();

		wd.registerObserver(ccd);
		wd.registerObserver(sd);
		wd.measurementChanged(15, 1005, 60);
		System.out.println("-------------------");
		wd.registerObserver(fd);
		wd.removeObserver(ccd);
		wd.measurementChanged(12, 1015, 40);
	}
}
