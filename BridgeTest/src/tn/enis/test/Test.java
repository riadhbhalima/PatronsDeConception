package tn.enis.test;

import tn.enis.couleur.Bleu;
import tn.enis.couleur.Jaune;
import tn.enis.couleur.Rouge;
import tn.enis.forme.Carre;
import tn.enis.forme.Cercle;
import tn.enis.forme.Triangle;

public class Test {
	public static void main(String[] args) {

		Cercle cercle = new Cercle(new Rouge());
		System.out.println(cercle);
		Carre carre = new Carre(new Bleu());
		System.out.println(carre);
		
		Carre carre2 = new Carre(new Jaune());
		System.out.println(carre2);
		
		Triangle triangle = new Triangle(new Jaune());
		System.out.println(triangle);
	}
}
