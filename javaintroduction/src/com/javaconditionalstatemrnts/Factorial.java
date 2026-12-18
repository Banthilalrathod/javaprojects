package com.javaconditionalstatemrnts;
//factorial of a given number..?
//5
//5 * 4 * 3 * 2 * 1 = 120
import java.util.Scanner;

public class Factorial {
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number :"); 
		int n =sc.nextInt();
		
		int f = fact(n);
		System.out.println(f);
		
	}
	static int fact(int n){
		int fact = 1;
		for (int i=n; i>=1; i--) {
			fact = fact * i;		
			}
		return fact;
			
		
	}

}
