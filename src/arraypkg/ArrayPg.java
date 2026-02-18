package arraypkg;

import java.util.Scanner;

public class ArrayPg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] ar=new int[10];
		
		System.out.println("enter the numbers: ");
		for(int i=0;i<=9;i++) {
			ar[i]=sc.nextInt();
		}
		
		System.out.println("the numbers are: ");
		for(int i=0;i<=9;i++)
		{
			System.out.println(ar[i]);
		}

	}

}
