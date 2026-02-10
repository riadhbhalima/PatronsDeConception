package tn.enis.singleton;

public class Test {
	public static void main(String[] args) {

		ChocolateBoiler ch1 = ChocolateBoiler.getInstance();
		ChocolateBoiler ch2 = ChocolateBoiler.getInstance();
		System.out.println(ch1);
		System.out.println(ch2);

		ch1.fill();
		ch2.boil();
		ch1.drain();

		/*
		 * Singleton s1 = Singleton.getInstance(); Singleton s2 =
		 * Singleton.getInstance();
		 * 
		 * System.out.println(s1); System.out.println(s2);
		 * 
		 * s1.m(); s2.m();
		 */

	}
}
