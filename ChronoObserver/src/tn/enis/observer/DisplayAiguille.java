package tn.enis.observer;

import tn.enis.sujet.AbstractChrono;

public class DisplayAiguille implements DisplayObserver {
	private AbstractChrono abstractChrono;

	public DisplayAiguille(AbstractChrono abstractChrono) {
		super();
		this.abstractChrono = abstractChrono;
		this.abstractChrono.registerDisplayObserver(this);
	}

	@Override
	public void afficheTempsEcoule() {
		System.out.println("DisplayAiguille=" + abstractChrono.getHeure() + ":" + abstractChrono.getMinute() + ":"
				+ abstractChrono.getSeconde());
	}

}
