package tn.enis.test;

import tn.enis.beverage.Beverage;
import tn.enis.beverage.Tea;
import tn.enis.decorator.Milk;
import tn.enis.decorator.Mint;

public class Test {
	public static void main(String[] args) {
		Beverage b = new Tea();
		b = new Milk(b);
		b = new Milk(b);
		b = new Milk(b);
		b = new Mint(b);

		System.out.println(b.getDescription());
		System.out.println(b.cost());

	}
}
