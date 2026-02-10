package tn.enis.sujet;

import java.util.ArrayList;
import java.util.List;

import tn.enis.observer.DisplayObserver;
import tn.enis.observer.SonnerieObserver;

public class Chrono extends AbstractChrono {

	private List<DisplayObserver> displayObservers = new ArrayList<>();
	private List<SonnerieObserver> sonnerieObservers = new ArrayList<>();

	@Override
	public void tick(int seconde, int minute, int  heure) {
		this.heure = heure;
		this.minute = minute;
		this.seconde = seconde;

		notifyDisplayObservers();

		if (minute == 0 && seconde == 0) {
			notifySonnerieObservers();
		}

	}

	@Override
	public void registerSonnerieObserver(SonnerieObserver sonnerieObserver) {
		sonnerieObservers.add(sonnerieObserver);
	}

	@Override
	public void removeSonnerieObserver(SonnerieObserver sonnerieObserver) {
		sonnerieObservers.remove(sonnerieObserver);
	}

	@Override
	public void notifySonnerieObservers() {
		sonnerieObservers.forEach(s -> s.ding());
	}

	@Override
	public void registerDisplayObserver(DisplayObserver displayObserver) {
		displayObservers.add(displayObserver);
	}

	@Override
	public void removeDisplayObserver(DisplayObserver displayObserver) {
		displayObservers.remove(displayObserver);
	}

	@Override
	public void notifyDisplayObservers() {
		displayObservers.forEach(d -> d.afficheTempsEcoule());
	}

}
