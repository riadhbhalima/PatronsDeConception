package tn.enis.test;

class Car {

	private int wheels;
	private String color;

	public Car() {
	}

	@Override
	public String toString() {
		return "Car [wheels=" + wheels + ", color=" + color + "]";
	}

	public int getWheels() {
		return wheels;
	}

	public void setWheels(int wheels) {
		this.wheels = wheels;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

}

interface CarBuilder {

	void buildView();

	Car getResult();
}

class BlackCarBuilder implements CarBuilder {
	private Car car;

	public BlackCarBuilder() {
		car = new Car();
	}

	@Override
	public void buildView() {
		car.setColor("Black");
		car.setWheels(5);
	}

	@Override
	public Car getResult() {
		return car;
	}
}

class RedCarBuilder implements CarBuilder {
	private Car car;

	public RedCarBuilder() {
		car = new Car();
	}

	@Override
	public void buildView() {
		car.setColor("Red");
		car.setWheels(4);
	}

	@Override
	public Car getResult() {
		return car;
	}
}

class CarBuildDirector {

	private CarBuilder builder;

	public CarBuildDirector(CarBuilder builder) {
		this.builder = builder;
	}

	public void setBuilder(CarBuilder builder) {
		this.builder = builder;
	}

	public Car construct() {
		builder.buildView();
		return builder.getResult();
	}

}

public class Test {
	public static void main(String[] args) {
		CarBuilder redCarBuilder = new RedCarBuilder();
		CarBuildDirector carBuildDirector = new CarBuildDirector(redCarBuilder);
		System.out.println(carBuildDirector.construct());

		carBuildDirector.setBuilder(new BlackCarBuilder());
		System.out.println(carBuildDirector.construct());
	}
}
