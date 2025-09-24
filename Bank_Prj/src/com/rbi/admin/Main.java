package com.rbi.admin;

import java.util.Scanner;

import com.rbi.operation.Operation;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Operation op = new Operation();

		while (true) {

			System.out.println("Choose The Option");
			System.out.println("1.Create Account:\n2.Show Account Details:\n3.Balance Enquery:\n4.Diposit Amount:\n5.Withdraw Amount:");
			int x = sc.nextInt();

			switch (x) {

			case 1:
				op.Createaccount();
				break;
			

			case 2:
				op.ShowAccountDetails();
				break;
			case 3:
				op.Balanceenquery();
				break;
				
			case 4:
				op.DipositAmount();
				break;
				
			case 5:
				op.WithdrawalAmount();
				break;
				
				default:
					System.out.println("Enter The Correct Option");
					break;

			}

		}

	}

}
