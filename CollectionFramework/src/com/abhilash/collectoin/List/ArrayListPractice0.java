package com.abhilash.collectoin.List;

import java.util.ArrayList;

public class ArrayListPractice0 {
	public static void main(String args[]) {
		ArrayList<String> tags = new ArrayList<>();
		System.out.println(tags.size());
		
		tags.add("10");
		System.out.println(tags.size());
		
		tags.add("new");                             // first real array, capacity 10
		tags.add("sale");                            // writes elementData[1]

		System.out.println(tags.get(0));             // O(1): array load at index 0
		System.out.println(tags.size());
	}
}

