package tn.enis.forme;

import tn.enis.couleur.Couleur;

public class Carre extends Forme {

	public Carre(Couleur couleur) {
		super(couleur);
	}

	@Override
	public String toString() {
		return "Carre [couleur=" + couleur + "]";
	}
}
