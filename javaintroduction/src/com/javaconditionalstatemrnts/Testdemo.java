package com.javaconditionalstatemrnts;

import java.util.Scanner;

public class Testdemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter your age");
		int age =sc.nextInt();
		
		if (age>18) {
			System.out.println("you are eligible for voting ");
			System.out.println("-----CONGRUALTIONS------");
		}else {
			System.out.println("you are not eligible for voting");
		}

	}

}
