package com.abhilash.collectoin.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListMultiAdd2 {
	public static void main(String args[]) {
		List<String> fixed = Arrays.asList("A", "B");
		fixed.set(0, "x");
		// fixed.add("F"); // UnsupportedOperationException
		System.out.println(fixed);
		// Here Arrays.asList is fixed-size and allows set
		
		List<String> mutable = new ArrayList<String>(List.of("A", "B"));
		mutable.add("C"); // OK
		System.out.println(mutable);
		
		List<String> immutable = List.of("A", "B");
		//immutable.set(0, "X"); // UnsupportedOperationException
	}
}
