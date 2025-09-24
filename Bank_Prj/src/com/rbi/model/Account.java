package com.rbi.model;

public class Account {
	private int Account_No;
	private int Customer_Id;
	private String IFSC;
	private String Name;
	private String Branch_Name;
	private int Money;
	private String Account_Type;
	
	public String getAccount_Type() {
		return Account_Type;
	}
	public void setAccount_Type(String account_Type) {
		Account_Type = account_Type;
	}
	public int getAccount_No() {
		return Account_No;
		
	}
	public void setAccount_No(String Account_No ) {
		Account_No =Account_No;
	}
	
	public int getCustomer_Id() {
		return Customer_Id;
	}
	public void setCustomer_Id(int customer_Id) {
		Customer_Id = customer_Id;
	}
	public String getIFSC() {
		return IFSC;
	}
	public void setIFSC(String iFSC) {
		IFSC = iFSC;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getBranch_Name() {
		return Branch_Name;
	}
	public void setBranch_Name(String branch_Name) {
		Branch_Name = branch_Name;
	}
	public int getMoney() {
		return Money;
	}
	public void setMoney(int money) {
		Money = money;

}
}
