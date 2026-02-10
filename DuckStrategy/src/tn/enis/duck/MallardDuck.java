package tn.enis.duck;

import tn.enis.behavior.FlyWithWings;
import tn.enis.behavior.Quack;

public class MallardDuck extends Duck {

	public MallardDuck() {
		flyBehavior = new FlyWithWings();
		quackBehavior = new Quack();
	}

	@Override
	public void display() {
		System.out.println("MallardDuck");
	}

}
