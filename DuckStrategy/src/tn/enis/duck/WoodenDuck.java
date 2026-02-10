package tn.enis.duck;

import tn.enis.behavior.FlyNoWay;
import tn.enis.behavior.MuteQuack;

public class WoodenDuck extends Duck {

	public WoodenDuck() {
		flyBehavior = new FlyNoWay();
		quackBehavior = new MuteQuack();
	}

	@Override
	public void display() {
		System.out.println("WoodenDuck");
	}

}
