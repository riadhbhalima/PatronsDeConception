package tn.enis.test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Test {

	public static void main(String[] args) {

		List<String> list = new LinkedList<>();
		list.add("A");
		list.add("B");
		list.add("C");
		list.add("D");
		list.forEach(s -> System.out.print(s + "\t"));
		System.out.println();
		long start = System.nanoTime();
	//	Iterator<String> iterator = list.iterator();
		list.removeIf(s -> "B".equals(s));
	/*	while (iterator.hasNext()) {
			String s = iterator.next();
			if ("B".equals(s)) {
				iterator.remove();
			}
		}*/
		long end = System.nanoTime();
		long duration = end - start; // en nanosecondes
		System.out.println("Duration: " + duration + " ns");

		
		//  for (String s : list) { if ("B".equals(s)) { list.remove(s); } } --> Exception
		 

		list.forEach(s -> System.out.print(s + "\t"));
		System.out.println();

	}

}
