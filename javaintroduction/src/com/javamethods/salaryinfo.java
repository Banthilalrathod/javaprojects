package com.javamethods;
import java.util.Scanner;
//with return type &without parameters
public class salaryinfo {
	
	Scanner sc =new Scanner(System.in);

	double basicsalary() {
		System.out.println("basic salary is");
		double bs = sc.nextDouble();
		return bs;
	}
	double rent() {
		System.out.println("rent is ");
		double re = sc.nextDouble();
		return re;
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");

		salaryinfo si=new salaryinfo ();

		double bs = si.basicsalary();

		double re = si.rent();


		double totalsalary=bs+re;
		System.out.println("total salary is :"+totalsalary);

		System.out.println("main method ended");	

	}

}
