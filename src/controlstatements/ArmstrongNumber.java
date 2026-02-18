package controlstatements;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		System.out.println("enter a number");
		Scanner sc=new Scanner(System.in);	
		int num=sc.nextInt();
		int original=num;
		int sum=0;
		while(num!=0){
			int d=num%10;
			sum= sum+ (d*d*d);
			num=num/10;
		}

		if(sum==original){
			System.out.println("number is Armstrong");
		}
		else{
			System.out.println("number is not armstrong");

		}

	}

}
