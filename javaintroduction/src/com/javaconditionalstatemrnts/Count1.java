package com.javaconditionalstatemrnts;
//counting a digit from a given number
// by using methods

import java.util.Scanner;

public class Count1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number you want to count");
		int n=sc.nextInt();
		 System.out.println("count is "+countdigit(n));
		
	}
	static int countdigit(int n) {
		int count = 0;
		while(n>0) {
			n=n/10;
			count++;
			
		}
		return count;
	}
	
}

	




