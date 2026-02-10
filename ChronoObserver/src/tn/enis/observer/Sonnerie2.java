package tn.enis.observer;

import tn.enis.sujet.AbstractChrono;

public class Sonnerie2 implements SonnerieObserver {
	private AbstractChrono abstractChrono;

	public Sonnerie2(AbstractChrono abstractChrono) {
		this.abstractChrono = abstractChrono;
		this.abstractChrono.registerSonnerieObserver(this);
		
	}

	@Override
	public void ding() {
		System.out.println("Sonnerie2: il est :" + abstractChrono.getHeure());
	}

}
