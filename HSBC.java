package com.myapp;

public class HSBC implements FDOperatons {
	
	@Override
	public void openFD(Customer customer, double amount, int years) {
		
		System.out.println("----HSBC INTEREST RATE----");
		System.out.println("Duration(years)\tInterest rate(%)");
		System.out.println("3\t\t\t3.0");
		System.out.println("4\t\t\t5.0");
		System.out.println("5\t\t\t6.0");
		System.out.println("---------------------------");
		if (customer.balance<50000) {
			System.out.println("Low balance");
			return;
			
		}
		if (amount>customer.balance) {
			System.out.println("Insufficient balance");
			return;
			
		}
//		P (1 + r/n)^(nt)
		// TODO Auto-generated method stub
		customer.balance -=amount;
		double rate= 50.5;
		double maturity= amount*Math.pow((1+rate)/100, years);
		System.out.println("FD ACCOUNT OPENED FOR" + years + "The maturity amount will be" + (amount+maturity) );
		System.out.println("Reamining account"+ customer.balance);
	}
}
