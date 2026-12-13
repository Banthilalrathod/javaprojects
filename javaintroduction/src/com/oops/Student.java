package com.oops;

public class Student {

	int id;
	String name;
	int age;
	String city;
	double fee;
	
	@Override
	public String toString() {
		return "Student [id=" + id +
				", name=" + name + 
				", age=" + age + 
				", city=" + city + 
				", fee=" + fee + 
				"]";
	}
	public Student(int id, String name, int age, String city, double fee) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.city = city;
		this.fee = fee;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public double getFee() {
		return fee;
	}
	public void setFee(double fee) {
		this.fee = fee;
	}
}


