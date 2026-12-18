package com.javaconditionalstatemrnts;
//counting a digit from a given number using while loop
import java.util.Scanner;

public class Count {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to count:");
		int n = sc.nextInt();
		int count =0;

		while ( n>0) {
			n=n/10 ;
			count++;
		}
			System.out.println(count);
		
	}
}

