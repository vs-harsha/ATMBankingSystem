package com.bank.atm;

import java.util.Scanner;

public class AtmInterface {

	Scanner sc = new Scanner(System.in);
	AtmOperations ops = new AtmOperations();

	void startATM() {

		int pin = 4335;

		System.out.println("Please Enter Your 4 Digit PIN:");
		int input = sc.nextInt();

		if (input != pin) {
			System.out.println("Your PIN is Incorrect");
			return;
		}

		System.out.println("1. Check Balance");
		System.out.println("2. Withdraw Amount");
		System.out.println("3. Deposit Money");
		System.out.println("Select Your Option:");

		int option = sc.nextInt();

		if (option == 1) {
			System.out.println("Your Balance is: " + ops.showBalance());
		} else if (option == 2) {
			System.out.println("Enter Withdraw Amount:");
			int amt = sc.nextInt();

			if (ops.withdraw(amt)) {
				System.out.println("Withdraw Successful");
				System.out.println("Remaining Balance: " + ops.showBalance());
			} else {
				System.out.println("Insufficient Balance");
			}
		} else if (option == 3) {
			System.out.println("Enter Deposit Amount:");
			int amt = sc.nextInt();

			if (ops.deposit(amt)) {
				System.out.println("Deposit Successful");
				System.out.println("Total Balance: " + ops.showBalance());
			} else {
				System.out.println("Invalid Deposit Amount");
			}
		} else {
			System.out.println("Invalid Option Selected");
		}
	}
}
