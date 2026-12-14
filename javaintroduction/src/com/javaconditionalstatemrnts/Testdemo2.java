package com.javaconditionalstatemrnts;
//else if ladder statements
import java.util.Scanner;

public class Testdemo2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your marks");
		double marks=sc.nextDouble();
		if(marks>100.0 || marks<0.0 ) {
			System.out.println("invalid marks..!!");
		}
		else if (marks >=90 && marks <=100) {
			System.out.println("O Grade  ");


		}
		else if(marks >=80 && marks <= 89) {
			System.out.println("A+ Grade");

		}
		else if (marks >=70 && marks <=79) {
			System.out.println("A Grade ");


		}
		else if (marks >=60&&marks <=69) {
			System.out.println("B+ Grade ");

		}
		else if (marks >=50&&marks<=59) {
			System.out.println("B Grade");

		}
		else if (marks >=40&& marks  <=49) {
			System.out.println("C Grade");

		}
		else {
			System.out.println("FAILED");
			

		}
	}
}






