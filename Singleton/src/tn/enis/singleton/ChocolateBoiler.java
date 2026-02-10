package tn.enis.singleton;

public class ChocolateBoiler {
	private boolean empty;
	private boolean boiled;

	private static ChocolateBoiler instance;

	private ChocolateBoiler() {
		empty = true;
		boiled = false;
	}

	public static ChocolateBoiler getInstance() {
		if (instance == null) {
			instance = new ChocolateBoiler();
		}
		return instance;
	}

	public void fill() {
		if (empty) {
			System.out.println("remplir la casserole avec du lait/chocolat");
			empty = false;
			boiled = false;
		}
	}

	public void boil() {
		if (!empty && !boiled) {
			System.out.println("faire bouillir");
			boiled = true;
		}
	}

	public void drain() {
		if (!empty && boiled) {
			System.out.println("vider la casserole");
			empty = true;
		}
	}

}
