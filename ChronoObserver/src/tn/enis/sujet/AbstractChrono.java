package tn.enis.sujet;

import tn.enis.observer.DisplayObserver;
import tn.enis.observer.SonnerieObserver;

public abstract class AbstractChrono {
	protected int seconde;
	protected int minute;
	protected int heure;

	public abstract void tick(int heure, int minute, int seconde);

	public abstract void registerSonnerieObserver(SonnerieObserver sonnerieObserver);
	public abstract void removeSonnerieObserver(SonnerieObserver sonnerieObserver);
	public abstract void notifySonnerieObservers();

	public abstract void registerDisplayObserver(DisplayObserver displayObserver);
	public abstract void removeDisplayObserver(DisplayObserver displayObserver);
	public abstract void notifyDisplayObservers();

	public int getSeconde() {
		return seconde;
	}

	public void setSeconde(int seconde) {
		this.seconde = seconde;
	}

	public int getMinute() {
		return minute;
	}

	public void setMinute(int minute) {
		this.minute = minute;
	}

	public int getHeure() {
		return heure;
	}

	public void setHeure(int heure) {
		this.heure = heure;
	}
	
	
}
