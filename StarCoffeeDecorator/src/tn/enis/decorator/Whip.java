package tn.enis.decorator;

import tn.enis.beverage.Beverage;

public class Whip extends CondimentDecorator {

	public Whip(Beverage beverage) {
		super(0.3f, "Whip", beverage);
	}

}
