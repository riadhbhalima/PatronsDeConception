package tn.enis.forme;

import tn.enis.couleur.Couleur;

public class Triangle extends Forme {

	public Triangle(Couleur couleur) {
		super(couleur);
	}

	@Override
	public String toString() {
		return "Triangle [couleur=" + couleur + "]";
	}
}
