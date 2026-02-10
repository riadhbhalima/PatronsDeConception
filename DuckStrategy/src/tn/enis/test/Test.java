package tn.enis.test;

import java.util.ArrayList;
import java.util.List;

import tn.enis.behavior.FlyRocketPowered;
import tn.enis.duck.Duck;
import tn.enis.duck.MallardDuck;
import tn.enis.duck.RedHeadDuck;
import tn.enis.duck.RubberDuck;
import tn.enis.duck.WoodenDuck;

public class Test {
	public static void main(String[] args) {

		List<Duck> ducks = new ArrayList<>();
		ducks.add(new MallardDuck());
		ducks.add(new RedHeadDuck());
		ducks.add(new WoodenDuck());
		ducks.add(new RubberDuck());
		ducks.forEach(d -> {
			d.display();
			d.swim();
			// acces au comportement fly
			d.performFly();
			if (d instanceof MallardDuck) {
				System.out.println("L'aigle attaque");
				d.setFlyBehavior(new FlyRocketPowered());
				d.performFly();
			}
			d.performQuack();
			System.out.println("---------------------");
		});

	}
}
