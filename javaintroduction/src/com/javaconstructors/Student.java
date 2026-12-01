package com.javaconstructors;
// Default constructor

public class Student {
// we can assign values directly to instance variables
	int id=101;
	String name="Banthi";
	int age=22 ;
	
	public static void main(String[] args) {
	// below object is created with the help of default constructor
		Student s = new Student();
		
		System.out.println(s.id);
		System.out.println(s.name);
		System.out.println(s.age);
		
		
	}

}
