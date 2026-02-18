package oops;

import java.util.Scanner;

interface Bank{
	public void accountDetails();
	public void balance();
	public void withdrawn();
	public void deposite();
}
public class HDFC implements Bank {

	Scanner sc=new Scanner(System.in);
	int balance=25000;
	int accNo;
	static String bankName="HDFC";
	String branch="pallikara";
	String IFSC="hdfc1234";
	
	public static void main(String[] args) {
		HDFC obj1=new HDFC();
		obj1.accountDetails();
		obj1.balance();
		obj1.withdrawn();
		obj1.deposite();

	}

	@Override
	public void accountDetails() {
		System.out.println("enter you account no: ");
		accNo=sc.nextInt();
		System.out.println("account no: "+ accNo + "\n" +"branch: "+ branch+ "\n" +"IFSC code: " +  IFSC+ "\n" +"current balance: "+ balance + "\n" +"bank name: "+ bankName);
	}

	@Override
	public void balance() {
		
		System.out.println("current balance ="+ balance);
		
	}

	@Override
	public void withdrawn() {
		
		System.out.println("enter withdrawn: ");
		int withdrawn=sc.nextInt();
		if(withdrawn<=balance) {
			balance -=withdrawn;
			System.out.println("current balance= "+ balance);
		}else {
			System.out.println("insufficient balance");
		}
	}

	@Override
	public void deposite() {
		
		System.out.println("enter deposite: ");
		int deposite=sc.nextInt();
		balance+=deposite;
		System.out.println("current balance= "+ balance);
	}

}
