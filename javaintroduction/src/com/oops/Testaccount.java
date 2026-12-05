package com.oops;

public class Testaccount {

	public static void main(String[] args) {

		Account a = new Account();

		//accessing the data outside of the classes
		//this can lead to data manipulation 
		//a.accountid=-123;
		//a.name="jhgfk";
		//a.balance=-10000;


		a.setAccountid(123);
		System.out.println(a.getAccountid());

		a.setName("Banthi");
		System.out.println(a.getName());
		
		a.setBalance(10000);
		System.out.println(a.getBalance());
	}


}
