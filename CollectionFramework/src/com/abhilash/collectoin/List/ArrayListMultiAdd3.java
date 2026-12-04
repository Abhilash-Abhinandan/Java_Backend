package com.abhilash.collectoin.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListMultiAdd3 {
	public static void main(String args[]) {
		List<String> names = new ArrayList<>(List.of("Asha", "Ravi", "Mina"));
		names.removeIf(name -> name.startsWith("R"));
		System.out.println(names);
		
//		Iterator<String> iterator = names.iterator();
//		
//		while(iterator.hasNext()) {
//			String name = iterator.next();
//		
//			System.out.println(name);
//		}
		
//		System.out.println(names);
	}
}
