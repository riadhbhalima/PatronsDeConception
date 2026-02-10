package tn.enis.forme;

import tn.enis.couleur.Couleur;

public class Cercle extends Forme {

	public Cercle(Couleur couleur) {
		super(couleur);
	}

	@Override
	public String toString() {
		return "Cercle [couleur=" + couleur + "]";
	}
}
