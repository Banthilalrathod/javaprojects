package com.javaconditionalstatemrnts;

import java.util.Scanner;

public class Testdemo7 {

	public static void main(String[] args) {
		String yn = "";
	
		do {
			
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number");
		int a = sc.nextInt();
		
		System.out.println("enter the second number ");
		int b = sc.nextInt();
		
		int result= 0;
		System.out.println("enter a symbol to proceed like + - * / %");
		String symb=sc.next();
		switch (symb) {
		case "+" -> result = a + b;
		case "-" -> result = a - b;
		case "*" -> result = a * b;
		case "/" -> result = a / b;
		case "%" -> result = a % b;
		}
		System.out.println("the result is "+result);
		System.out.println("do you want to continue ?? click y for yes , n for no");
		yn = sc. next();
	}
	while (yn.equalsIgnoreCase("y"));
		System.out.println("main method ended");

}
}
