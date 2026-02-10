package tn.enis.forme;

import tn.enis.couleur.Couleur;

public abstract class Forme {
	protected Couleur couleur;

	protected Forme(Couleur couleur) {
		super();
		this.couleur = couleur;
	}
}
