package tn.enis.observer;

import tn.enis.sujet.AbstractChrono;

public class Sonnerie1 implements SonnerieObserver {
	private AbstractChrono abstractChrono;

	public Sonnerie1(AbstractChrono abstractChrono) {
		this.abstractChrono = abstractChrono;
		this.abstractChrono.registerSonnerieObserver(this);
	}

	@Override
	public void ding() {
		System.out.println("Sonnerie1: il est :" + abstractChrono.getHeure());
	}

}
