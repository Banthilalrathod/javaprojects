package com.oops;

public class TestStudent {

	public static void main(String[] args) {

		Student s =new Student(101,"Banthi",22,"Hyderabad",28000.00);

		System.out.println(s);
		
		s.setId(101);
		System.out.println(s.getId());
		
		s.setName("Banthi");
		System.out.println(s.getName());
		
		s.setAge(22);
		System.out.println(s.getAge());
		
		s.setFee(28000.00);
		System.out.println(s.getFee());
	}
}