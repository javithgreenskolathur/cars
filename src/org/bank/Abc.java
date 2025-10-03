package org.bank;

@FunctionalInterface
public interface Abc {

//	Functional interfaces has only one abstract method
//	it can have multiple default and static method
	void add(int id);
	
	default void add1(String name) {
		System.out.println(name);
	}
	
	static void add2(double salary) {
		System.out.println(salary);
	}
	
	
}
