package com.javaconstructors;
//parameterized constructors
public class Student3 {

	int id;
	String name;
	int age;
	
	Student3(int st_id,String st_name,int st_age){
		id=st_id;
		name=st_name;
		age=st_age;
		
	}
	
	public static void main(String[] args) {
		
		Student3 s1 = new Student3(101,"Banthi",22);
		Student3 s2 = new Student3(102,"dheeraj",22);
		
		System.out.println("STudent details");
		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.age);
		
		System.out.println("STudent details");
		System.out.println(s2.id);
		System.out.println(s2.name);
		System.out.println(s2.age);

	}

}
