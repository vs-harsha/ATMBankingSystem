package com.bank.atm;

public class AtmMain {

	public static void main(String[] args) {

		System.out.println("*** Welcome To Our Bank ***");

		AtmInterface atm = new AtmInterface();
		atm.startATM();
	}
}
