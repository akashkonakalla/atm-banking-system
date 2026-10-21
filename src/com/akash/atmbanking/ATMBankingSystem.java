package com.akash.atmbanking;

import java.util.Scanner;

public class ATMBankingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		double balance = 44444.0;
		boolean exit = false;
		while (!exit) {
			System.out.println("\nEnter your choice");
			System.out.println("1. Check Balance\r\n" + "2. Deposit\r\n" + "3. Withdraw\r\n" + "4. Exit");
			int ch = sc.nextInt();
			switch (ch) {
			case 1 -> {

				System.out.println("Your current balance is : " + balance);
				break;
			}
			case 2 -> {
				System.out.println("Enter amount to deposit");
				float dep = sc.nextFloat();
				if (dep >= 0) {

					balance = balance + dep;
					System.out.println("Deposit successfully " + dep);
				} else
					System.out.println("Enter valid amount to deposit");
				break;
			}
			case 3 -> {
				System.out.println("Enter amount to withdraw");
				float with = sc.nextFloat();
				if (balance >= with) {

					balance = balance - with;
					System.out.println("Withdraw successfully " + with);
				} else
					System.out.println("Insufficient balance");
				break;

			}
			case 4 -> {
				System.out.println("Thank You for banking with us :)");
				exit = true;
				break;
			}
			default -> System.out.println("Invalid choice");
			}
		}

	}
}
