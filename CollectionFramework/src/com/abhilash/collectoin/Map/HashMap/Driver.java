package com.abhilash.collectoin.Map.HashMap;

import java.util.Map;
import java.util.TreeMap;

class Employee1 implements Comparable<Employee1> {
	private Integer empId;
	
	Employee1(int id) {
		this.empId = id;
	}
	
	// Overriding the compareTo();
	@Override
	public int compareTo(Employee1 e) {
		return this.empId.compareTo(e.empId);
	}
}

public class Driver {
	public static void main(String args[]) {
		Employee1 e1 = new Employee1(1111);
		Employee1 e2 = new Employee1(1112);
		
		Map<Employee1, String> emp1 = new TreeMap<>();
		emp1.put(e1, "Abhilash");
		emp1.put(e2, "Akash");
		
		System.out.println(emp1);
	
		for(Map.Entry<Employee1, String> entry : emp1.entrySet()) {
			System.out.println(entry.getValue());
		}
	}

}
