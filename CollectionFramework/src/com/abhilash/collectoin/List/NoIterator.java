package com.abhilash.collectoin.List;

import java.util.ArrayList;
import java.util.List;

public class NoIterator {
	public static void main(String args[]) {
		List<String> names = new ArrayList<String>();
		names.add("Abhi");
		names.add("Arun");
		names.add("John");
		
		if(names.contains("Arun")) {
			names.remove("John");
		}
		
		System.out.println(names);
	}
}
