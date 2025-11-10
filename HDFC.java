package com.myapp;

public class HDFC implements FDOperatons {
	
	@Override
	public void openFD(Customer customer, double amount, int years) {
		if (customer.balance<50000) {
			System.out.println("Low balance");
			return;
			
		}
		if (amount>customer.balance) {
			System.out.println("Insufficient balance");
			return;
			
		}
		
		customer.balance -=amount;
		double rate= 20.5;
		double maturity= amount*Math.pow(1+rate/100, years);
		System.out.println("FD ACCOUNT OPENED FOR" + years + "The maturity amount will be" + maturity );
		System.out.println("Reamining account"+ customer.balance);
	}
}
