package com.abhilash.collectoin.Map.HashMap;

public class Employee {
	int id;
	
	Employee(int id) {
		this.id = id;
	}
	
	@Override public boolean equals(Object obj) {
		if(!(obj instanceof Employee other)) {
			return false;
		}
		
		return this.id == other.id;
	}
	
	// If u do not override then the result will be false because default override inherits from Object class
	// And the default equals() compares the object reference just like "==";
	// Now in the override equals() it compares only the id's not the default reference;
	
	public static void main(String[] args) {
		Employee e1 = new Employee(100);
		Employee e2 = new Employee(100);
		
		System.out.println(e1.equals(e2));
	}
}
