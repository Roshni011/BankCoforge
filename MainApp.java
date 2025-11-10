package com.myapp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MainApp {

	MainApp() {
		isr = new InputStreamReader(System.in);
		buff = new BufferedReader(isr);
	}
	Customer mObject;
	BankOperations mOperations;
	BufferedReader buff;
	InputStreamReader isr;
	String operation, choice;
	public static void main(String[] args){
		MainApp myObj = new MainApp();
		myObj.mOperations = new BankOperations();
		System.out.println("Welcome to Indian Banking System ... IBS\nPlease select your bank\n1. ICICI\n2. HDFC\n3. HSBC\n4. AXIS\n5. SBI");
		try {
			myObj.choice = myObj.buff.readLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		switch(Integer.parseInt(myObj.choice)) {
		case 1: myObj.mOperations.setSelectedBank("ICICI");break;
		case 2: myObj.mOperations.setSelectedBank("HDFC");break;
		case 3: myObj.mOperations.setSelectedBank("HSBC");;break;
		case 4: myObj.mOperations.setSelectedBank("AXIS");;break;
		case 5: myObj.mOperations.setSelectedBank("SBI");;break;
		default: System.out.println("No bank selected!!");
		}
		
		while(true) {System.out.println("Please select your Operation\n1. Create Account\n2. Deposit\n3. Withdraw\n4. Open FD\n5. Apply Loan");
		try {
			myObj.operation = myObj.buff.readLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
		switch(Integer.parseInt(myObj.operation)) {
		case 1: myObj.mOperations.createAccount();break;
		case 2: myObj.mOperations.depositMoney();break;
		case 3: myObj.mOperations.withdrawMoney();break;
		case 4: myObj.mOperations.openFD();break;
		case 5: myObj.mOperations.applyLoan();break;
		default: System.out.println("No Operation selected!!");
		}
		
	}}

}
