package arraypkg;

import java.util.Scanner;

public class SumandAvg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the size of array");
		
		int arraySize=sc.nextInt();
		int[] ar=new int[arraySize];
		
		System.out.println("enter the numbers: ");
		for(int i=0;i<arraySize;i++)
		{
			ar[i]=sc.nextInt();
		}
		
		System.out.println("the sum of numbers are: ");
		int sum=0;
		for(int i=0;i<arraySize;i++)
		{
			sum=sum+ar[i];
		}
		System.out.println(sum);
		
		System.out.println("the avg of numbers are: " + sum/arraySize);
		
	}

}
