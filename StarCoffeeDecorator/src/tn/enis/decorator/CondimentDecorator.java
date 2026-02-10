package tn.enis.decorator;

import tn.enis.beverage.Beverage;

public abstract class CondimentDecorator extends Beverage {
	protected Beverage beverage;

	public CondimentDecorator(float prix, String description, Beverage beverage) {
		super(prix, description);
		this.beverage = beverage;
	}

	@Override
	public float cost() {
		return prix + beverage.cost();
	}

	@Override
	public String getDescription() {
		return beverage.getDescription() + " with " + description;
	}

	public Beverage getBeverage() {
		return beverage;
	}

}
