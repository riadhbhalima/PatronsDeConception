package tn.enis.test;

import java.io.IOException;
import java.util.Scanner;

class Button { // ON OFF
	private State current;

	public Button() {
		current = OFF.instance();
	}

	public void setCurrent(State s) {
		current = s;
	}

	public void push() {
		current.push(this);
	}
}

interface State {
	 void push(Button b);
}

class ON implements State {
	private static ON inst = new ON();

	private ON() {
	}

	public static State instance() {
		return inst;
	}
	@Override
	public void push(Button b) {
		b.setCurrent(Intermediaire.instance());
		System.out.println("   turning Intermediaire");
	}
}

class OFF implements State {
	private static OFF inst = new OFF();

	private OFF() {
	}

	public static State instance() {
		return inst;
	}

	 @Override
	public void push(Button b) {
		b.setCurrent(ON.instance());
		System.out.println("  turning ON");
	}
}

class Intermediaire implements State {
	private static Intermediaire inst = new Intermediaire();

	private Intermediaire() {
	}

	public static State instance() {
		return inst;
	}

	 @Override
	public void push(Button b) {
		b.setCurrent(OFF.instance());
		System.out.println("   turning OFF");
	}
}

public class Test {
	public static void main(String[] args) throws IOException {
		Scanner is = new Scanner(System.in);
		Button btn = new Button();
		while (true) {
			System.out.print("Press 'Enter'");
			is.nextLine();
			btn.push();
		}
	}
}
