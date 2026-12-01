package com.abhilash.collectoin.List;

import java.util.ArrayList;
import java.util.List;

public class ArrayList0 {
	public static void main(String args[]) {
		List<String> names = List.of("Abhi", "Rahul");
//		names.add("Kunal"); // java.lang.UnsupportedOperationException
		
		// Under the hood
		List<String> newNames = new ArrayList<>(names);
		newNames.add("Kunal");
		System.out.println(newNames);
	}
}
