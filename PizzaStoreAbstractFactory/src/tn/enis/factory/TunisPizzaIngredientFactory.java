package tn.enis.factory;

import tn.enis.ingredient.Cheese;
import tn.enis.ingredient.Clam;
import tn.enis.ingredient.CrunchyDough;
import tn.enis.ingredient.Dough;
import tn.enis.ingredient.Garlic;
import tn.enis.ingredient.Mozzarella;
import tn.enis.ingredient.Onion;
import tn.enis.ingredient.Palourde;
import tn.enis.ingredient.PlumTomatoSauce;
import tn.enis.ingredient.Sauce;
import tn.enis.ingredient.Spinach;
import tn.enis.ingredient.Veggies;

public class TunisPizzaIngredientFactory implements PizzaIngredientFactory {
	@Override
	public Dough createDough() {
		return new CrunchyDough();
	}

	@Override
	public Sauce createSauce() {
		return new PlumTomatoSauce();
	}

	@Override
	public Cheese createCheese() {
		return new Mozzarella();
	}

	@Override
	public Veggies[] createVeggies() {
		Veggies[] veggies = { new Garlic(), new Onion(), new Spinach() };
		return veggies;
	}

	@Override
	public Clam createClam() {
		return new Palourde();
	}

}
