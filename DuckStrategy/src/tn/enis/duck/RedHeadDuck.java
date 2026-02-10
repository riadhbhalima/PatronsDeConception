package tn.enis.duck;

import tn.enis.behavior.FlyWithWings;
import tn.enis.behavior.Quack;

public class RedHeadDuck extends Duck {

	public RedHeadDuck() {
		flyBehavior = new FlyWithWings();
		quackBehavior = new Quack();
	}

	@Override
	public void display() {
		System.out.println("RedHeadDuck");
	}

}
