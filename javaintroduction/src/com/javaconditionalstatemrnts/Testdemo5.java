package com.javaconditionalstatemrnts;

import java.util.Scanner;

public class Testdemo5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter jersey number");
		int jerseynumber=sc.nextInt();

		switch(jerseynumber) {
		case 7 :
			System.out.println("mahendra singh dhoni");
			System.out.println("thala for a reason ");
			System.out.println("mr cool captain");
			break;
		case 18:
			System.out.println("Virat kohli");
			System.out.println("aggressive palayer"); 
			System.out.println("the GOAT");
			break;
		case  45 :
			System.out.println("rohit sharma");
			System.out.println("pull short artist");
			System.out.println("hit man");
			break;
		default:
			System.out.println("player not found");



		}

	}
}
