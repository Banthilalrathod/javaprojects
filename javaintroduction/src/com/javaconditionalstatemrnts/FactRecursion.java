package com.javaconditionalstatemrnts;
// factorial using recursion 
import java.util.Scanner;
//recursion : Calling the method inside the same method 
public class FactRecursion {
	static int fact(int  n) {
		if (n == 0 || n==1) {
			return 1;		
		}
		return  n* fact (n-1);
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number :"); 
		int n =sc.nextInt();
		
		int f = fact(n);
		System.out.println(f);
		
		
	}

}
