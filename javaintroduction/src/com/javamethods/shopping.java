package com.javamethods;
import java.util.Scanner;
//3)with return type & without parameters
public class shopping {
	Scanner sc = new Scanner(System.in);
	
	double laptops(){
		double laptop=0;
		System.out.println("enter laptop price");
		double lt = sc.nextDouble();
		
		System.out.println("enter quantity");
		int qty=sc.nextInt();
		
		 laptop=qty*lt;
		return laptop;
		}
	
	double mobiles() {
		double mobile =0;
		System.out.println("enter mobile price");
		double mb=sc.nextDouble();
		
		System.out.println("enter quantity");
		int qtyy =sc.nextInt();
		mobile = mb*qtyy;
	
		return mobile;
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		shopping sp=new shopping();
		
		double lt=sp.laptops();
		double mb=sp.mobiles();
		
		
		double totalprice=lt+mb;
		System.out.println("total shopping is:"+(totalprice));
		
		System.out.println("main method ended");

	}

}
