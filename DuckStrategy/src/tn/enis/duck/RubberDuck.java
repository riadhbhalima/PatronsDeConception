package tn.enis.duck;

import tn.enis.behavior.FlyNoWay;
import tn.enis.behavior.Squeak;

public class RubberDuck extends Duck {

	public RubberDuck() {
		flyBehavior = new FlyNoWay();
		quackBehavior = new Squeak();
	}

	@Override
	public void display() {
		System.out.println("RubberDuck");
	}

}
