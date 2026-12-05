package com.oops;

public class Account {

	private int accountid;
	private String name;
	private double balance;

	public void setAccountid(int accountid){
		this.accountid=accountid;
	}
	public int getAccountid(){
		return accountid;
	}
	public void setName(String Name) {
		this.name=Name;

	}
	public String getName() {
		return name;
	}
	public void setBalance(double balance) {
		if (balance>0) {
			this.balance=balance;
		}
		else {
			System.out.println("invalid balance!!");
		}

	}


	public double getBalance() {
		return balance;

	}

}


