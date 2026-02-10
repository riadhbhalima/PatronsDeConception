package tn.enis.test;

import tn.enis.store.TunisStylePizzaStore;
import tn.enis.store.PizzaStore;
import tn.enis.store.SfaxStylePizzaStore;

public class Test {

	public static void main(String[] args) {
		PizzaStore sfaxps = new SfaxStylePizzaStore();
		sfaxps.orderPizza("cheese");
		System.out.println("-----------------");
		PizzaStore tunisps = new TunisStylePizzaStore();
		tunisps.orderPizza("pepperoni");

	}

}
