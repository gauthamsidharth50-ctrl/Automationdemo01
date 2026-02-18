package task1;

import java.util.Scanner;

public class ArraySort {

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
		
		System.out.println("before sorting: ");
		for(int i=0; i<size;i++) {
			System.out.println(a[i]);
		}
		
		System.out.println("after sorting: ");
		
		 for (int i = 0; i < size - 1; i++) {
	            for (int j = 0; j < size - 1 - i; j++) {
	                if (a[j] > a[j + 1]) {
	                    int temp = a[j];
	                    a[j] = a[j + 1];
	                    a[j + 1] = temp;
	                }
	            }
	        }
		for(int i=0; i<size;i++) {
			System.out.println(a[i]);
		}
	}

}
