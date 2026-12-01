package com.abhilash.collectoin.List;

import java.util.ArrayList;
import java.util.List;

public class ArrayList1 {
	public static void main(String args[]) {
		ArrayList<String> options = new ArrayList<String>(List.of("Standard", "express", "insured"));
		options.add(1, "gift-wrap");
		// [standard, gift-wrap, express, insured]
		// shifts express and insured one slot to the right
		
		String removed = options.remove(2);
		// removed = express
		// shifts insured one slot to the left and clears the old last slot for GC
		
		System.out.println(options);
		System.out.println(removed);
	}
}
