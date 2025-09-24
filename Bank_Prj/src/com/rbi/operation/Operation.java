package com.rbi.operation;

import java.util.Scanner;
import com.rbi.model.*;

import com.rbi.admin.Main;
import com.rbi.model.Account;

public class Operation {
	public Account ar[] = new Account[100];
	int count = 0;

	Scanner sc = new Scanner(System.in);

	public String bn = "SBI ";// bank name
	public int an = 10001;// Account No
	public int am;// Total Balance

	// Method CreatAccount********************************

	public void Createaccount() {

		Account ac = new Account();
		
		System.out.println("Enter The Customer Name:");
		ac.setName(sc.nextLine());

		System.out.println("Enter the Customer ID:");
		ac.setCustomer_Id(sc.nextInt());

		System.out.println("Enter The IFSC Code:");
		ac.setIFSC(sc.next());

		System.out.println("Enter The Branch Name:");
		ac.setBranch_Name(sc.next());

		System.out.println("Enter Your account type if Saving=S or if Current=C");

		ac.setAccount_Type(sc.next());

		System.out.println("Enter Your Deposite Amount:");
		int i;

		while (true) {
			i = sc.nextInt();
			if (i > 500) {
				ac.setMoney(i);
				break;
			} else {
				System.out.println("Your Enterd Amount is Less than 500");
			}

		}

	
		System.out.println("Name:" + ac.getName());
		System.out.println("Customer Id:" + ac.getCustomer_Id());
		System.out.println("IFSC code:" + ac.getIFSC());
		System.out.println("Account Type:" + ac.getAccount_Type());
		System.out.println("Branch Name:" + ac.getBranch_Name());
		System.out.println("Your Diposit Amount:" + ac.getMoney());
		System.out.println("If Your Information is correct Press 1");
		am = ac.getMoney();
		int a = sc.nextInt();
		an++;

		if (a < 2 && a >= 1) {
			System.out.println("Your Acoount Created Successfully!");
			System.out.println("Your Account No:" + bn+an);
		} 
		else {
			System.out.println("Sorry! Try again");
		}

		ar[count] = ac;
		count++;

	}

	// METHOD
	// SHOW ACCOUNT DETAILS***************************************

	public void ShowAccountDetails() {

		Account ac = new Account();
		System.out.println("Enter Your Id");
		int o = sc.nextInt();

		for (int i = 0; i <= count; i++) {
			if (ar[i] != null && o == ar[i].getCustomer_Id()) {

				System.out.println("Account Holder Name:" + ar[i].getName());
				System.out.println("Customer Id:"+ar[i].getCustomer_Id());
				System.out.println("Account Number:" + bn + an);
				System.out.println("Account Holder IFSC:" + ar[i].getIFSC());
				System.out.println("Account Holder Account Type:" + ar[i].getAccount_Type());
				System.out.println("Account Holder Balance:" + am);
				System.out.println("Account Holder Balance:" + ar[i].getBranch_Name());
                break;
			} 
			else {
				System.out.println("Incorrect Id, pls try again");
				break;
			}
		}

	}

	// Method Balanceenquery********************************

	public void Balanceenquery() {

		Account ac = new Account();
		System.out.println("Enter Your Id:");
		int l = sc.nextInt();

		for (int i = 0; i <= count; i++) {
			if (ar[i] != null && l == ar[i].getCustomer_Id()) {
				System.out.println(ar[i].getName() + " Your Bank Balance is:" + am);
				break;

			} else {
				System.out.println("Incorrect Id, pls try again");
				break;
			}
		}

	}

	// METHOD DEPOSIT AMOUNT***************************

	int j;

	public void DipositAmount() {
		Account ac = new Account();
		System.out.println("Enter Your Id");
		int k = sc.nextInt();

		for (int i = 0; i <= count; i++) {
			if (ar[i] != null && k == ar[i].getCustomer_Id()) {

				System.out.println("Enter Your Diposit Amount:");
				j = sc.nextInt();
				System.out.println("*Recently Diposited Amount:" + j);
				am = am + j;
				System.out.println("Your Account Balance:" + am);
				break;

			} else {
				System.out.println("Incorrect Id, pls try again");
				break;
			}

		}

	}

	// METHOD WITHDRAWALAMOUNT*************************************

	public void WithdrawalAmount() {
		Account ac = new Account();
		System.out.println("Enter Your Id");
		int w = sc.nextInt();
		int wt;

		for (int i = 0; i <= count; i++) {
			if (ar[i] != null && w==ar[i].getCustomer_Id()) {

				System.out.println("Enter Your Withdrwal Amount:");
				wt = sc.nextInt();
				System.out.println("Successfully Withdrwal Your Amount:" + wt);
				am = am - wt;
				System.out.println("Your Account Balance:" + am);
				break;

			} else {
				System.out.println("Incorrect Id, pls try again");
			}
		}
	}

}
