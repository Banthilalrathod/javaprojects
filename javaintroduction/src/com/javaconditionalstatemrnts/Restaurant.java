package com.javaconditionalstatemrnts;

import java.util.Scanner;
//NESTED SWITCH CASE
public class Restaurant {

	public static void main(String[] args) {
		String yn = "";
		Scanner sc = new Scanner(System.in);
		System.out.println("welcome to the Restaurant");
		double vegcost = 0;
		double nonvg_cost=0;
		do {
			System.out.println("enter the category");
			String catg = sc.next();
			

			
			switch(catg) {
			case "veg" ->{
				String vyn="";

				do {
					System.out.println("enter the item");
					String item = sc.next();


					switch(item) {
					case "vg"->{
						System.out.println("VEG BIRYANI --500/-");
						double vg =500;
						vegcost=vg+vegcost;
					}
					case "pp"->{
						System.out.println("PALAK PANEER --600/-");
						double pp =600;
						vegcost=pp+vegcost;

					}
					case "mp"->{
						System.out.println("MATTAR APNEER --550/-");
						double mp = 550;
						vegcost = mp+vegcost;
					}
					default ->
					System.out.println("item not available");
					}
					System.out.println("do you want to continue  VEG ITEMS!! click y for yes and n for no");
					vyn = sc.next();

				}while (vyn.equalsIgnoreCase("y"));
				System.out.println("total veg cost"+vegcost);
			}
			case "nonveg" ->{
				String nvyn="";
				do {
					System.out.println("enter the item");
					String item = sc.next();

					switch(item) {
					case "mb"->{
						System.out.println("MUTTON BIRYANI --700/-");
						double mb=700;
						nonvg_cost=mb+nonvg_cost;

					}
					case "cb"->{
						System.out.println("CHICKEN BIRYANI --700/-");
						double cb=700;
						nonvg_cost=cb+nonvg_cost;
					}
					case "fb"->{
						System.out.println("FISH BIRYANI --700/-");
						double fb=700;
						nonvg_cost=fb+nonvg_cost;

					}
					default->
					System.out.println("item not available");
					}
					System.out.println("do you want to continue NON VEG!! click y for yes and n for no");
					nvyn = sc.next();
				}while(nvyn.equalsIgnoreCase("y"));
				System.out.println("total nonveg cost"+nonvg_cost);	
			}	
			default->
			System.out.println("category not available");
			}
			System.out.println("Do you want to continue with categories click Y for Yes N for N..?");
			yn = sc.next();

		}while(yn.equalsIgnoreCase("y"));
		System.out.println("total cost veg + non-veg"+ ( vegcost+nonvg_cost ));
	}
}

