package com.oopsencapsulation;

public class BankAccount {
	private String aname;
	private int aid;
	private long accountno;
	private double balance=5000;
	{
		accountno++;
	}


	public String getAname() {
		return aname;
	}



	public void setAname(String aname) {
		this.aname = aname;
	}



	public int getAid() {
		return aid;
	}



	public void setAid(int aid) {
		this.aid = aid;
	}



	public long getAccountno() {
		return accountno;
	}



	public void setAccountno(int accountno) {
		this.accountno = accountno;
	}



	public double getBalance() {
		return balance;
	}



	public void setBalance(int balance) {
		this.balance = balance;
	}
   public void deposit(double amount) {
	   if(amount>0) {
		   balance+=amount;
	   }
	   
	   }
   public void withdraw(double amount){
	   if(amount>=balance) {
		   balance=balance-amount;
	   }
		
	}
}


