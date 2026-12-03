package com.abhilash.collectoin.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Way of adding multiple items in a ArrayList
public class ArrayListMultiAdd {
	public static void main(String args[]) {
		ArrayList<String> roles = new ArrayList<>();

		roles.addAll(List.of("ADMIN", "USER", "SUPPORT"));
		Collections.addAll(roles, "AUDITOR", "BILLING");

		List<String> defaults = List.of("READ", "WRITE");
		roles.addAll(defaults);
		
		System.out.println(roles);
		System.out.println(defaults);
	}
}
