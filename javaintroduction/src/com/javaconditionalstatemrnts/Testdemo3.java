package com.javaconditionalstatemrnts;
//else if ladder 
import java.util.Scanner;

public class Testdemo3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your age ");
		int age = sc.nextInt();
		if(age <0) {
			System.out.println("invalid age..!!");


		}
		else if (age >=0 && age <=5) {
			System.out.println("BABY ");

		}
		else if (age >=6 && age <=12) {
			System.out.println(" CHILD ");

		}
		else if (age >=13 && age <=18) {
			System.out.println(" TEENAGE ");

		}
		else if (age >=19 && age <=35) {
			System.out.println("YOUNG AGE  ");

		}
		else if (age >=36 && age <=60) {
			System.out.println("SENIOR AGE  ");

		}
		else if (age >61 ) {
			System.out.println("SENIOR CITIZEN   ");

		}

	}

}
