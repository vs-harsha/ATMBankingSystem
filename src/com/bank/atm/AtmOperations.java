package com.bank.atm;

public class AtmOperations {

	private int balance = 50000;

	int showBalance() {
		return balance;
	}

	boolean withdraw(int amount) {
		if (amount > 0 && amount <= balance) {
			balance = balance - amount;
			return true;
		}
		return false;
	}

	boolean deposit(int amount) {
		if (amount >= 200 && amount <= 100000) {
			balance = balance + amount;
			return true;
		}
		return false;
	}
}
