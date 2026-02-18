package task1;

import java.util.Scanner;

public class GreatestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of the array: ");
		int size=sc.nextInt();
		int[] ar= new int[size];
		for(int i=0;i<size;i++) {
			ar[i]=sc.nextInt();
		}
		int max=ar[0];
		for(int i=0;i<size;i++) {
			if(ar[i]>max) {
				max=ar[i];
			}
		}
		
		System.out.println("greatest element: " + max);

	}

}
