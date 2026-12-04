package com.abhilash.collectoin.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorRemove {
	public static void main(String args[]) {
		List<String> names = new ArrayList<>();
		names.add("Abhi");
		names.add("Arun");
		names.add("John");
		
		Iterator<String> iterator = names.iterator();

		while (iterator.hasNext()) {
		    String name = iterator.next();

		    if (name.equals("Arun")) {
		        iterator.remove();
		    }
		}
		
		System.out.println(names);
	}
}
