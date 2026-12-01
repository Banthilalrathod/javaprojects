package com.javamethods;
//4)with return type and with parameters 
import java.util.Scanner;

public class areainfo {
	static double areaoftriangle(double base,double height ) {
		
		return  0.5*base * height;	
	}
	static double areaofsquare(double side) {
		return side*side;
	}
	static double areaofrectangle(double length,double breadth) {
		return length*breadth;
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter base");
		double b=sc.nextDouble();
		
		System.out.println("enter height");
		double h=sc.nextDouble();
		
		double total_aot=areaoftriangle(b,h);
		System.out.println("area of triangle is :"+total_aot);
		
		
		System.out.println("enter square side value:");
		double side=sc.nextDouble();
		
		double areasq =areaofsquare(side);
		System.out.println("area off square is :"+areasq);
		
		System.out.println("enter length:");
		double l=sc.nextDouble();
		
		System.out.println("enter breadth");
		double br=sc.nextDouble();
		
		double area_rect=areaofrectangle(l,br);
		System.out.println("area of rectangle is :"+(area_rect));
		
		
		
		
		
		
	}

}
