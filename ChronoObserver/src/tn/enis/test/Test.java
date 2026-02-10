package tn.enis.test;

import tn.enis.observer.DisplayAiguille;
import tn.enis.observer.DisplayNumerique;
import tn.enis.observer.DisplayObserver;
import tn.enis.observer.Sonnerie1;
import tn.enis.observer.Sonnerie2;
import tn.enis.observer.SonnerieObserver;
import tn.enis.sujet.AbstractChrono;
import tn.enis.sujet.Chrono;

public class Test {
	public static void main(String[] args) {
		AbstractChrono chrono = new Chrono();
		SonnerieObserver sonnerie1 = new Sonnerie1(chrono);
		SonnerieObserver sonnerie2 = new Sonnerie2(chrono);
		DisplayObserver display1 = new DisplayNumerique(chrono);
		DisplayObserver display2 = new DisplayAiguille(chrono);
		for (int i = 3595; i < 5000; i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.print("erreur");
			}
			chrono.tick(i % 60, (int) ((i % 3600) / 60), (int) (i / 3600));
		}
	}

}
