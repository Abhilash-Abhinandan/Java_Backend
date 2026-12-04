package com.abhilash.collectoin.List;

import java.util.ArrayList;
import java.util.List;

public class ArrayListRemoveBug {
	public static void main(String args[]) {
		List<String> names = new ArrayList<String>();
		names.add("John");
		names.add("John");
		names.add("John");
		
		for(int count = 0; count < names.size(); count++) {
			if(names.get(count).equals("John")) {
				names.remove(count);
				count--; // If we do not write this line then this is the bug
			}
		}
		
		System.out.println(names);
	}
}
