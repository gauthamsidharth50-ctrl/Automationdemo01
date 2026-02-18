package objectmethodpkg;

import java.util.Scanner;

public class Bank {
	int accNo;
	String accName;
	String accBranch;
	int balance;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Bank obj1=new Bank();
		Bank obj2=new Bank();
		obj1.accNo=1234;
		obj1.accName="jaida";
		obj1.accBranch="pallikkara";
		obj1.balance=35000;
		obj1.bankDetails();
		
		obj2.accNo=5678;
		obj2.accName="jinsa";
		obj2.accBranch="pallikkara";
		obj2.balance=50000;
		obj2.bankDetails();
		
	}
	
	public void bankDetails() {
		System.out.println("account no: "+accNo);
		System.out.println("account name: "+accName);
		System.out.println("account branch: "+accBranch);
		System.out.println("account balance: "+balance);
		System.out.println();
	}

}
