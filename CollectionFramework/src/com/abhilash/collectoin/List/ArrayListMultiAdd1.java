package com.abhilash.collectoin.List;

import java.util.List;
import java.util.ArrayList;

public class ArrayListMultiAdd1 {
	public static void main(String args[]) {
		ArrayList<String> queue = new ArrayList<String>(List.of("A", "D"));
		queue.addAll(1, List.of("B", "C"));
		
		//Here the existing tail (D) shifts right by two slots. For small lists, readability wins. 
		
		System.out.println(queue);
	}
}
