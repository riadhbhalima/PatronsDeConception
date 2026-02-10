package tn.enis.test;

import tn.enis.duck.Duck;
import tn.enis.duck.MallardDuck;
import tn.enis.duck.TurkeyAdapter;
import tn.enis.turkey.Turkey;
import tn.enis.turkey.WildTurkey;

public class TestAdapter {

	public static void main(String[] arg) {
		Duck mallard = new MallardDuck();
		Turkey wild = new WildTurkey();
		Duck turkeyAdapter = new TurkeyAdapter(wild);
		Duck[] tab = new Duck[2];
		tab[0] = mallard;
		tab[1] = turkeyAdapter;
		for (int i = 0; i < 2; i++) {
			tab[i].quack();
			tab[i].fly();
		}

	}

}
