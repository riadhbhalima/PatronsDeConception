package tn.enis.subject;

import tn.enis.observer.Observer;

public interface Subject {
	void registerObserver(Observer observer);

	void removeObserver(Observer observer);

	void notifyObservers();

}
