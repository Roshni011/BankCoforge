package com.myapp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BankOperations {
	BufferedReader buff=new BufferedReader(new InputStreamReader(System.in));
	Customer customer= new Customer();
	String selectedBank;
	
	public void setSelectedBank(String bankName) {
		this.selectedBank=bankName;
	}
	void createAccount() {
		System.out.println("Create Account Selected selected!!\n Enter your name:");
try {
	customer.custName=buff.readLine();
	System.out.println("Enter Amount:");
	double initialdeposit = Double.parseDouble(buff.readLine());
	customer.balance=initialdeposit;
	System.out.println("Account create for "+customer.custName);
	System.out.println("Account balance updated:" + customer.balance);
} catch (IOException e) {
	// TODO Auto-generated catch block
	
	e.printStackTrace();
}
	}
	
	void depositMoney() {
		System.out.println("Deposit selected!!\n ENTER AMOUNT:");
		double amount;
		try {
			amount = Double.parseDouble(buff.readLine());
			customer.balance+=amount;
			System.out.println("Your updated balance:" + customer.balance);
		} catch (NumberFormatException | IOException e) {
			System.out.println("Invalid input for deposit ");
			e.printStackTrace();
		} 
		
		
	}
	void withdrawMoney() {
		System.out.println("withdrawlmoney selected");
		System.out.println("ENTER AMOUNT TO WITHDRAWL MONEY..");
		try {
		double amount=Double.parseDouble(buff.readLine());
		double minbalance=5000;
		if(amount>customer.balance) {
		System.out.println("insufficient balance");
		}
		else if((customer.balance-amount)<minbalance) {
		System.out.println("withdwal denied ! min balance of Rs."+minbalance+"must be maintained.");
		}
		else if((customer.balance-amount)>minbalance){
			System.out.println("Your balance has been deduted");
		}
		} catch (NumberFormatException | IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		}
	}
	
	void openFD() {
		System.out.println("OpenFD selected!!");
		try {
			double fdAmount=Double.parseDouble(buff.readLine());
			System.out.println("Enter Duration:");
			int years=Integer.parseInt(buff.readLine());
			FDOperatons fd=null;
			switch(selectedBank.toUpperCase()) {
			case "ICICI": fd= new ICICI(); break;
			case "SBI": fd= new SBI(); break;
			case "HDFC": fd= new HDFC(); break;
			case "HSBC": fd= new HSBC(); break;
			case "AXIS": fd= new Axis(); break;
			}
			if(fd!=null && customer!=null) {
				fd.openFD(customer, fdAmount, years);}
				else if(customer==null) {
					System.out.println("No account found");
				}
			
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	void applyLoan() {
		System.out.println("Apply Loan selected!!");
	}
}
