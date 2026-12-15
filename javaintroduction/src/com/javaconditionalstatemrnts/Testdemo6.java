package com.javaconditionalstatemrnts;

import java.util.Scanner;

public class Testdemo6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the day");
		String day=sc.next();

		switch(day) {
		case "mon"->{ 
		System.out.println("boring day");
		System.out.println("lazy day");
		}
		case "tue","wed","thu" ->System.out.println("working days ");
		case "fri"->System.out.println("day before weekend ");
		case "sat","sun"->{
			System.out.println("weekend days ");
			System.out.println("holidays , entertainment days");
		}
		default-> 
		System.out.println("day not found");
		}


	}
}

