package tn.enis.decorator;

import tn.enis.beverage.Beverage;
import tn.enis.beverage.Coffee;
import tn.enis.beverage.Tea;

public class Mint extends CondimentDecorator {

	public Mint(Beverage beverage) {
		super(0.5F, "Mint", beverage);
		// v2: avec appel de méthode récursive
		Beverage current = getParent(beverage);
		
		if (current instanceof Coffee) {
			throw new RuntimeException("impossible de décorer le café avec de la menthe");
		}

	}

	private Beverage getParent(Beverage current) {
		if (!(current instanceof Coffee) && !(current instanceof Tea)) {
			return getParent(((CondimentDecorator)current).getBeverage());
		}
		return current;
	}

	/*// V1 --> sans méthode récursive, avec boucle while
	 public Mint(Beverage beverage) {
		super(0.5F, "Mint", beverage);
 
		Beverage current = beverage;
		while (!(current instanceof Coffee) && !(current instanceof Tea)) {
			current = ((CondimentDecorator)current).getBeverage();
		}
 
		if (current instanceof Coffee) {
			throw new RuntimeException("impossible de décorer le café avec de la menthe");
		}
 
	}
	 */
}
