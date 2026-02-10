package tn.enis.observer;

import tn.enis.sujet.AbstractChrono;

public class DisplayNumerique implements DisplayObserver {
	private AbstractChrono abstractChrono;

	public DisplayNumerique(AbstractChrono abstractChrono) {
		super();
		this.abstractChrono = abstractChrono;
		this.abstractChrono.registerDisplayObserver(this);
	}

	@Override
	public void afficheTempsEcoule() {
		System.out.println("DisplayNumerique=" + abstractChrono.getHeure() + ":" + abstractChrono.getMinute() + ":"
				+ abstractChrono.getSeconde());
	}

}
