package com.abhilash.collectoin.List;

import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedList0 {
	public static void main(String args[]) {
		LinkedList<String> queue = new LinkedList<String>();
		queue.addLast("auth");
		queue.addLast("payment");
		queue.addFirst("edge");
		
		String head = queue.removeFirst();    	// edge
		String middle = queue.get(1);
		
		ListIterator<String> it = queue.listIterator(1);
		it.add("fraud-check");
		System.out.println(queue);
	}
	
	// Time complexity
}
