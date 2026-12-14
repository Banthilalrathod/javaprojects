package com.javaconditionalstatemrnts;

import java.util.Scanner;

public class Testdemo4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your name");
		String name=sc.nextLine();
		System.out.println("have any blacklogs");
		boolean backlogs=sc.nextBoolean();
		if (backlogs =true ) {
			System.out.println("you are rejected");
			
			}
		else if(backlogs = false ) {
			System.out.println("eligible for further process");
			
		}
		System.out.println("Enter your cgpa"); 
		float cgpa = sc.nextFloat();
		 if (cgpa <70.0) {
			 System.out.println("you are rejected");
			
			
		}
		 else  {
			 System.out.println("eligible for further process");
			 
		 }
		 System.out.println("do you know java  ");
		 boolean java  = sc.nextBoolean();
		 if ( java =true ) {
			 
			 
		 }
		
		
		
		
	}


	

}
