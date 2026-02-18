package task1;

import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of the array: ");
		int size = sc.nextInt();
		int[] a=new int[size];
	
		
		System.out.println("enter the elements: ");
		for(int i=0; i<size;i++) {
			a[i]=sc.nextInt();
		}
		
		
		int start=0;
		int end=size-1;
		while(start<end) {
			int temp=a[start];
			a[start]=a[end];
			a[end]=temp;
			
			start++;
			end--;
		}
		
		System.out.println("after revsersing: ");
		for(int i=0; i<size;i++) {
			System.out.print(a[i]+ " ");
		}
	}

}
