package com.javaconstructors;
//no-arg constructors
public class Student1 {
	int id;
	String name;
	int age;
	String college;
//we use no-arg constructors when we have common values 
	Student1(){
		id=101;
		name="Banthi";
		age=22;
		
		
	}
	
	public static void main(String[] args) {
		
		Student1 s1 = new Student1();
		
		System.out.println("student id :"+s1.id);
		System.out.println("student name"+s1.name);
		System.out.println("student age:"+s1.age);


	}

}
